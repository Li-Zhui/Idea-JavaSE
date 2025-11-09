package Encapsulation.MovieInformationDisplay;

import java.util.Scanner;

/*
展示电影中的全部信息（每部电影展示：名称，价格）。
允许用户根据电影编号（ id ）来查询某个电影的详细信息。
 */
public class Test {
    public static void main(String[] args) {
        Movie[] movies = new Movie[5];
        movies[0] = new Movie("夏洛特烦恼", 9.5, 1);
        movies[1] = new Movie("环太平洋", 9.5, 2);
        movies[2] = new Movie("玉子爱情故事", 9.5, 3);
        movies[3] = new Movie("飞驰人生", 9.5, 4);
        movies[4] = new Movie("海贼王", 9.5, 5);

        //5.创建电影操作类，专门负责电影数据的业务。
        MovieOperator mp = new MovieOperator();
        mp.showMovies(movies);
        System.out.println("请输入您想查找电影的id：");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        mp.searchMovie(movies, n);

    }
}