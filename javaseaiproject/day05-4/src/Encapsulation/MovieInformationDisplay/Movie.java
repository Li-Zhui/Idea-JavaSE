package Encapsulation.MovieInformationDisplay;
//电影类。
public class Movie {
    //1.创建Movie类，属性为name,price,id。
        private String name;
        private double price;
        private int id;
        //2.创建Movie类构造器，为属性赋值。(实体类一定有一个有参和一个无参构造器，并且内部属性都经过封装。)
        public Movie(String name,double price,int id){
            this.name = name;
            this.price = price;
            this.id = id;
        }
        public Movie(){};


        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }


}
