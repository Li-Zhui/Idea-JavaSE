package Encapsulation.MovieInformationDisplay;
//电影操作类。
public class MovieOperator {

    //记住电影对象的数组。
    private Movie[] movies;

    //3.创建方法，展示电影信息。
    public static void showMovies(Movie[] movies){
        for (int i = 0; i < movies.length; i++) {
            System.out.println("电影名称：" + movies[i].getName() + " 价格：" + movies[i].getPrice() + " 编号：" + movies[i].getId());
        }
    }

    //4.创建方法，根据编号查询电影信息。
    public static void searchMovie(Movie[] movies, int id){
        for(int i = 0; i < movies.length; i++){
            if(id == movies[i].getId()){
                System.out.println("电影名称：" + movies[i].getName() + " 价格：" + movies[i].getPrice() + " 编号：" + movies[i].getId());
            }
        }
    }


}
