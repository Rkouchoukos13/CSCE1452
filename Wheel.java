/*
 * Ryan Kouchoukos
 */
public class Wheel 
{
private double Diameter;
private double Width;
public Wheel()
{
	this.Diameter = 16.0;
	this.Width = 1.0;
}

public Wheel ( double aD, double aW)
{
	this.setDiameter(aD);
	this.setWidth(aW);
}
public double getDiameter()
{
	return this.Diameter;
}
public double getWidth()
{
	return this.Width;
}
public void setDiameter(double aD)// this sets the parameters for the wheel diameter
{
	if(aD<16 || aD>55)
		this.Diameter = 16;
	else
		this.Diameter = aD;
}
public void setWidth(double aW)
{
	if(aW<1 || aW>2.5)
		this.Width = 1;
	else
		this.Width = aW;
}
public String toString()// this prints the properties of a wheel
{
	return "[Wheel] Diameter: "+this.Diameter+" Width: "+this.Width+"";
}
public boolean equals(Wheel aWheel)
{
	return aWheel != null &&
			this.Diameter == aWheel.getDiameter() &&
			this.Width == aWheel.getWidth();
}



}
