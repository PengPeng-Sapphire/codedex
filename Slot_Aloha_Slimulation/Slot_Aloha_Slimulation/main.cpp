#include <iostream>
#include <vector>
#include <cstdlib>
#include <ctime>
#include <cmath>

using namespace std;

// ----------- 参数 ----------- //
const int M = 50;             // 站点个数
const double Ttime = 1.0;     // 发送一个包所需时间
const double slot = 1.0;      // 时槽长度
const int total_success_packet = 10000; // 目标：成功发送10000个包
const double X = 30;          // 包生成参数 (X < M)

// ----------- 全局变量 ----------- //
vector<double> mgtime(M);      // 每个站点下一次生成包的时间点
vector<double> mtime(M);       // 每个站点下一次发包对齐到的时槽
vector<int> state(M, 0);       // 站点状态 0=STANDBY,1=TRANSMIT,2=COLLISION
vector<int> mplen(M, 1);       // 每个包长度为1
int success_packet = 0;        // 成功包计数
double Splen = 0;              // 成功包的总长度
double Tplen = 0;              // 总发送的包长度（含冲突的）
double now_time = 0;           // 仿真当前时间

// ----------- 初始化 ----------- //
void init() {
    srand((unsigned)time(0));
    for (int i = 0; i < M; i++) {
        mgtime[i] = (Ttime / log(1 - X / M)) * log((double)rand() / RAND_MAX);
        mtime[i] = (floor(mgtime[i] / slot) + 1) * slot;
    }
}

// ----------- 模拟 ----------- //
void simulate() {
    while (success_packet < total_success_packet) {
        now_time += slot;  // 时间前进一个slot

        // 1. 找到所有在当前slot发包的站点
        vector<int> idx;
        for (int i = 0; i < M; i++) {
            if (fabs(mtime[i] - now_time) < 1e-6) { // 精度修正
                idx.push_back(i);
            }
        }

        // 2. 判断是否冲突
        if (idx.size() == 1) {
            // 只有1个包，发送成功
            int i = idx[0];
            success_packet++;
            Splen += mplen[i];
            Tplen += mplen[i];
            // 下次包产生时间
            mgtime[i] = now_time + (Ttime / log(1 - X / M)) * log(1 - (double)rand() / RAND_MAX);
            mtime[i] = (floor(mgtime[i] / slot) + 1) * slot;
        }
        else if (idx.size() > 1) {
            // 冲突
            for (int i : idx) {
                Tplen += mplen[i];
                // 随机等待重新发包
                mtime[i] = now_time + (Ttime / log(1 - X / M)) * log((double)rand() / RAND_MAX);
                mtime[i] = (floor(mtime[i] / slot) + 1) * slot;
            }
        }
    }
}

// ----------- 输出结果 ----------- //
void result() {
    double traffic = Tplen / now_time;
    double throughput = Splen / now_time;
    cout << "-------- 仿真结束 --------" << endl;
    cout << "总模拟时间: " << now_time << endl;
    cout << "总发送包长度(Tplen): " << Tplen << endl;
    cout << "成功发送包长度(Splen): " << Splen << endl;
    cout << "Traffic(信道负载): " << traffic << endl;
    cout << "Throughput(吞吐量): " << throughput << endl;
    cout << "信道利用率: " << throughput / traffic << endl;
}

// ----------- 主函数 ----------- //
int main() {
    init();
    simulate();
    result();
    return 0;
}
