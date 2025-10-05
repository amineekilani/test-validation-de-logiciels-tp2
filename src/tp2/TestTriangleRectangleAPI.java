package tp2;

public class TestTriangleRectangleAPI
{
    public static void main(String[] args)
    {
        TriangleRectangleAPI t=new TriangleRectangleAPI(8,4);

        long start=System.currentTimeMillis();
        float surface=t.surface();
        long duration=System.currentTimeMillis()-start;

        System.out.println("Résultat API : " + surface);
        System.out.println("Durée de réponse : " + duration + " ms");

        if (surface==16.0f)
        {
            System.out.println("Test surface API : OK");
        }
        else
        {
            System.out.println("Test surface API : Échec");
        }
        if (duration<=500)
        {
            System.out.println("Test délai (<= 0.5 s) : OK");
        }
        else
        {
            System.out.println("Test délai : Trop lent");
        }
    }
}