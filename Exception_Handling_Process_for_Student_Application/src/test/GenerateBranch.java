package test;

public class GenerateBranch
{
  public String generate(String code)
  {
	  return switch(code)
	  {
	  case "01" :yield "CSE";
	  case "02":yield "EEE";
	  case "03":yield "ECE";
	  case "04":yield "CIVIL";
	  case "05":yield "MECH";
	  default: yield null;
	  };
  }
}
