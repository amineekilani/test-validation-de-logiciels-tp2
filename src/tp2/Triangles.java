package tp2;

import java.util.ArrayList;

public class Triangles
{
    private ArrayList<TriangleRectangle> triangles=new ArrayList<>();
    public void add(TriangleRectangle t)
    {
        triangles.add(t);
    }

    public void remove(int index)
    {
        if (index>=0 && index<triangles.size())
        {
            triangles.remove(index);
        }
    }

    public TriangleRectangle findByIndex(int index)
    {
        if (index>=0 && index<triangles.size())
        {
            return triangles.get(index);
        }
        return null;
    }

    public int size()
    {
        return triangles.size();
    }
}