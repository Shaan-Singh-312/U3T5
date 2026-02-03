public class Prism {
    private int length;
    private int width;
    private int height;

    public Prism(int l, int w, int h){
        length = l;
        width = w;
        height = h;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public String dimensions(){
        return "Length = " + length +  ",\n" + "Width = " + width + ",\n" + "Height = " + height;
    }

    public int volume(){
        return length * width * height;
    }

    public int surfaceArea(){
        return 2 * (width * length + length * height + width * height);
    }
}
