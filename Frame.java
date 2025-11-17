/*
 * Ryan Kouchoukos
 */
public class Frame 
{
private double Size;
private String Type;


public Frame()
{
	this.Size = 18.5;
	this.Type = "Diamond";
}
public Frame(double aS, String aT)
{
	this.setSize(aS);
	this.setType(aT);
}
public double getSize()
{
	return this.Size;
}
public String getType()
{
	return this.Type;
}
public void setSize(double aS)
{
	if(aS<18.5 || aS>60)
		this.Size = 18.5;
	else
		this.Size = aS;
}
public void setType(String aT) // this sets the different types of values that are allowed for the bike types
{
	if(aT == null)
		this.Type = "Diamond";
	else if( aT.equalsIgnoreCase("Step-Through"))
		this.Type = "Step-Through";
	else if( aT.equalsIgnoreCase("Truss"))
		this.Type = "Truss";
	else if( aT.equalsIgnoreCase("Penny-Farthing"))
		this.Type = "Penny-Farthing";
	else
		this.Type = "Diamond";
}
public String toString()
{
	return "[Frame] Size: "+this.Size+" Type: "+this.Type;
}
public boolean equals(Frame aF)
{
	return aF != null &&
			this.Size == aF.getSize() &&
			this.Type.equals(aF.getType());
}

}
