package tp2;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TriangleRectangleAPI extends TriangleRectangle
{
    public TriangleRectangleAPI(float base, float hauteur)
    {
        super(base, hauteur);
    }

    @Override
    public float surface()
    {
        try
        {
            String expr="("+getBase()+"*"+getHauteur()+")/2";
            String url="https://api.mathjs.org/v4/?expr=" + expr;
            HttpClient client=HttpClient.newHttpClient();
            HttpRequest request=HttpRequest.newBuilder().uri(URI.create(url)).build();
            HttpResponse<String> response=client.send(request, HttpResponse.BodyHandlers.ofString());
            return Float.parseFloat(response.body());
        }
        catch (Exception e)
        {
            System.out.println("Erreur API : "+e.getMessage());
            return -1;
        }
    }
}