public class Dice {
    private int numSides;
    private int value;
    private int numRolls;

    public Dice(int s){
        numSides = s;
        value = 0;
        numRolls = 0;
    }

    public int getSides(){
        return numSides;
    }

    public void setSides(int s){
        numSides = s;
    }

    public int getRollCount(){
        return numRolls;
    }

    public int getRollValue(){
        return value;
    }

    public int roll(){
        numRolls++;
        value = (int)(Math.random() *numSides) + 1;
        return value;
    }


}
