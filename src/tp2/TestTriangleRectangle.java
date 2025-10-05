package tp2;

public class TestTriangleRectangle
{
    public static void main(String[] args)
    {
        TriangleRectangle t1=new TriangleRectangle(8,4);
        float expectedSurface=16f;
        System.out.println("Test surface : "+(t1.surface()==expectedSurface?"OK":"Échec"));

        TriangleRectangle t2=new TriangleRectangle(3,4);
        float expectedPerimetre=12f;
        System.out.println("Test périmètre : "+(Math.abs(t2.perimetre()-expectedPerimetre)<0.01?"OK":"Échec"));

        TriangleRectangle t3=new TriangleRectangle(5,3);
        t3.toIsocele();
        System.out.println("Test toIsocele : "+(t3.getBase()==t3.getHauteur()?"OK":"Échec"));

        TriangleRectangle t4=new TriangleRectangle(0,0);
        t4.setToRectangle();
        System.out.println("Test setToRectangle : "+((t4.getBase()==1 && t4.getHauteur()==1)?"OK":"Échec"));
    }
}