public class Bankszamla {
    int osszeg;
    private  Bankszamla(){
        osszeg = 0;
    }
    private static Bankszamla Instance;
    public static Bankszamla getInstance(){ //kiegészíthető synchronized kulcsszóval a szálbiztonság érdekében
        if(Instance == null){
            Instance = new Bankszamla();
            return Instance;
        }
        else return Instance;
    }
    public void penzBe(int osszeg){
        this.osszeg += osszeg;
    }
    public void penzKi(int osszeg){
        this.osszeg -= osszeg;
    }
}
