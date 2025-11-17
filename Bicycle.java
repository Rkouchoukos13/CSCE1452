/*
 * Ryan Kouchoukos
 */
public class Bicycle 
{ // these variables are created using the wheel and frame classes that I created
private String Make;
private Wheel FrontWheel;
private Wheel BackWheel;
private Frame Frame;

public Bicycle()
{
	this.Make = "none";
	this.FrontWheel = new Wheel();
	this.BackWheel = new Wheel();
	this.Frame = new Frame();
}
public Bicycle(String aM, Wheel FW, Wheel BW, Frame aF)
{
	this.setMake(aM);
	this.setFrontWheel(FW);
	this.setBackWheel(BW);
	this.setFrame(aF);
}

public String getMake() 
{
	return Make;
}

public void setMake(String make) 
{
	Make = make;
	if(make!= null)
		this.Make = make;
	else
		this.Make = "none";
}

public Wheel getFrontWheel() 
{
	return FrontWheel;
}

public void setFrontWheel(Wheel frontWheel) 
{
	if(frontWheel != null)
		this.FrontWheel = frontWheel;
	else
		this.FrontWheel = new Wheel();
}

public Wheel getBackWheel() 
{
	return BackWheel;
}

public void setBackWheel(Wheel backWheel) 
{
	if(backWheel != null)
		this.BackWheel = backWheel;
	else
		this.BackWheel = new Wheel();
}

public Frame getFrame() 
{
	return Frame;
}

public void setFrame(Frame frame) 
{
	if(frame != null)
		this.Frame = frame;
	else
		this.Frame = new Frame();
}
public String toString()
{
	return "[Bicycle] Make: "+this.Make+" Front Wheel: "+this.FrontWheel+" Back Wheel "+this.BackWheel+" Frame: "+this.Frame+"";
}
public boolean equals(Bicycle aB)// this code compares two bicycles to see if their properties are equal
{
	return aB != null && this.Make.equals(aB.getMake()) &&
			this.FrontWheel.equals(aB.getFrontWheel()) &&
			this.BackWheel.equals(aB.getBackWheel()) &&
			this.Frame.equals(aB.getFrame());
}


}
