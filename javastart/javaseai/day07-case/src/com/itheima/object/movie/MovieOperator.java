package com.itheima.object.movie;

public class MovieOperator {
    //创建一个电影类型的数组
    private Movie[] movies;
    public MovieOperator(Movie[] movies) {
        this.movies = movies;
    }

    //展示全部电影信息
    public void printAllMovies(){
        System.out.println("——————————全部电影信息————————————");
        for (int i = 0; i < movies.length; i++) {
            Movie m =  movies[i];
            System.out.println("编号" + m.getId());
            System.out.println("名称" + m.getName());
            System.out.println("价格" + m.getPrice());
            System.out.println("---------------------------------------");
        }
    }

    public void searchMovieById(int id){
        for (int i = 0; i < movies.length; i++) {
            Movie m = movies[i];
            if (m.getId() == id){
                System.out.println("电影详情如下");
                System.out.println(m.getName());
                System.out.println(m.getPrice());
                return;
            }
        }
        System.out.println("没有该电影信息");


    }
}
