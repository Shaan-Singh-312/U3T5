public class Spinner {
    private int num;
    private int spinValue;
    private int spinCount;
    private int spinSum;

    public Spinner(int n){
        num = n;
        spinCount =0;
        spinSum = 0;
        spinValue = 0;
    }

    public int getSpinCount() {
        return spinCount;
    }

    public int getSpinValue() {
        return spinValue;
    }

    public int getSpinSum() {
        return spinSum;
    }

    public void spin(){
        spinCount++;
        spinValue = (int)(Math.random() * num) + 1;
        spinSum += spinValue;
    }

    public double averageSpin(){
        return (double) spinSum/spinCount;
    }
}
