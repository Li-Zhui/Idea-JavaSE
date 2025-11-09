package Demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieService {
    //4.准备以一个集合容器，存储全部电影信息
    private static List<Movie> movies = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    public void start() {
        //3.春被操作界面:GUI界面/cmd命令做
        while (true) {
            System.out.println("====电影信息操作系统====");
            System.out.println("1.上架");
            System.out.println("2.下架某个电影");
            System.out.println("3.查询某个电影");
            System.out.println("4.封杀某个明星");
            System.out.println("5.退出");
            System.out.println("请你输入操作命令:");

            String command = sc.next();
            switch (command) {
                case "1":
                    //上架（独立功能独立成方法）
                    addMovie();
                    break;
                case "2":
                    //下架
                    dleteMovie();
                    break;
                case "3":
                    //查询
                    queryMovie();
                    break;
                case "4":
                    //封杀
                    deleteStar();
                    break;
                case "5":
                    //退出
                    System.out.println("退出系统");
                    return;
                default:
                    System.out.println("命令错误，请重新输入");
                    break;
            }
        }
    }
    /**
     * 下架电影
     */

    private void dleteMovie() {
        System.out.println("====下架电影====");
        System.out.println("请输入要下架的电影名称：");
        String name = sc.next();
        for(int i = 0; i < movies.size(); i++) {
            if(name.equals(movies.get(i).getName())) {
                movies.remove(i);
                System.out.println("下架成功");
                return;
            } else {
                System.out.println("没有找到该电影");
            }
        }
    }

    private void deleteStar() {
        System.out.println("====封杀明星====");
        System.out.println("请输入要封杀的明星名称：");
        String starName = sc.next();
        for(int i = 0; i < movies.size(); i++){
            if(starName.equals(movies.get(i).getActor())) {
                movies.remove(i);
                System.out.println("封杀成功");
                return;
            }
            else {
                System.out.println("没有找到该明星");
            }
        }

    }

    /**
     * 根据某个电影名称查询某部电影对象展示出来
     */
    private void queryMovie() {
        System.out.println("====查询电影====");
        System.out.println("请输入要查询的电影名称：");
        String name = sc.next();
        //根据电影名称找到某部电影对象并返回
        Movie movie = queryMovieByName(name);
        if(movie != null) {
            System.out.println("电影名称：" + movie.getName() + " 价格：" + movie.getPrice() + " 演员：" + movie.getActor() + " 评分：" + movie.getScore());
            //Data注解重写了toString方法所以可以直接输出movie对象
        }
        else {
            System.out.println("没有找到该电影");
        }
    }

    //根据电影名称查询电影对象并返回
    public Movie queryMovieByName(String name) {
        for(Movie movie : movies) {
            if(name.equals(movie.getName())) {
                return movie;
            }
        }
        return null;//代表没有找到电影对象
    }

    /**
     * 上架电影
     */
    private void addMovie() {
        System.out.println("====上架电影====");
        //分析：每点击一次上架，就是新增一部电影，每部电影是一个电影对象封装数据的
        //1.创建电影对象，封装电影信息
        Movie movie = new Movie();
        //2.给电影对象注入数据
        System.out.println("请输入电影名称：");
        movie.setName(sc.next());
        System.out.println("请输入主演：");
        movie.setActor(sc.next());
        System.out.println("请输入评分：");
        movie.setScore(sc.nextDouble());
        System.out.println("请输入价格：");
        movie.setPrice(sc.nextDouble());
        //3.把电影对象添加到集合中去
        movies.add(movie);
        System.out.println("上架成功");
    }

}
