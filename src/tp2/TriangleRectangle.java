package tp2;

public class TriangleRectangle
{
    private float base;
    private float hauteur;

    public TriangleRectangle(float b, float h)
    {
        this.base=b;
        this.hauteur=h;
    }

    public float getBase()
    {
        return this.base;
    }
    public void setBase(float b)
    {
        this.base=b;
    }

    public float getHauteur()
    {
        return this.hauteur;
    }
    public void setHauteur(float h)
    {
        this.hauteur=h;
    }

    public float surface()
    {
        return (this.base*this.hauteur)/2;
    }

    public float perimetre()
    {
        double hypothenuse=Math.sqrt((this.base*this.base)+(this.hauteur*this.hauteur));
        return (float)(this.base+this.hauteur+hypothenuse);
    }

    public void toIsocele()
    {
        this.hauteur=this.base;
    }

    public void setToRectangle()
    {
        if (this.base==0 || this.hauteur==0)
        {
            this.base=1;
            this.hauteur=1;
        }
    }
}