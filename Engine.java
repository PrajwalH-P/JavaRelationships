package com.MR360.Relationship;

public class Engine {
String type;
int cc;
int noOfCyn;

Engine(String type , int cc , int noOfCyn)
{
	this.type = type;
	this.cc = cc;
	this.noOfCyn = noOfCyn;
}
void engineDetails()
{
System.out.println("Type is" +type);
System.out.println("CC is"+cc);
System.out.println("Number Of Cylinders"+noOfCyn);
}
}
