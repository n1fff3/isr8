public class Calculator {
    public int add(int a, int b){
        return a + b;
    }
    public int dif(int a, int b){
        return a - b;
    }
    public int div(int a, int b){
        return a / b;
    }
    public int times(int a, int b){
        return a * b;
    }
    public int solver(){
        //5*x-15=320
        //x=(320+15)/5
        return div(add(320, 15), 5);
    }
    public int solverZimina(){
        int a = times(16, 5);
        int b = div(a, 2);
        return add(b, 27);
    }
}
