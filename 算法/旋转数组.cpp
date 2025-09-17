#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

struct Move {
    int start;
    int end;
};

// 按起点从小到大排序（可扩展为 start 相同按 end 排）
bool cmp(const Move& a, const Move& b) {
    return a.start < b.start;
}

int main() {
    int n, m;
    cout << "请输入教室数量 n 和要搬运的课桌数量 m：" << endl;
    cin >> n >> m;

    vector<Move> desks(m);
    cout << "请输入每张课桌的起点和终点教室编号（起点 < 终点）：" << endl;
    for (int i = 0; i < m; ++i) {
        cin >> desks[i].start >> desks[i].end;
    }

    sort(desks.begin(), desks.end(), cmp);

    vector<bool> used(m, false);
    int numMoved = 0, trips = 0;

    while (numMoved < m) {
        int current = 0;  // 当前搬运员所在位置
        for (int i = 0; i < m; ++i) {
            if (!used[i] && desks[i].start >= current) {
                current = desks[i].end;
                used[i] = true;
                numMoved++;
            }
        }
        trips++;
    }

    cout << "最少需要搬运的趟数为：" << trips << endl;

    return 0;
}
