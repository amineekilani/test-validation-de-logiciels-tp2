package tp2;

public class TestTriangles
{
    public static void main(String[] args)
    {
        Triangles liste=new Triangles();

        TriangleRectangle t1=new TriangleRectangle(3,4);
        TriangleRectangle t2=new TriangleRectangle(5,12);

        liste.add(t1);
        liste.add(t2);
        System.out.println("Test add() : "+(liste.size()==2?"OK":"Échec"));

        TriangleRectangle result=liste.findByIndex(1);
        System.out.println("Test findByIndex() : "+(result==t2?"OK":"Échec"));

        liste.remove(0);
        System.out.println("Test remove() : "+(liste.size()==1?"OK":"Échec"));
    }
}