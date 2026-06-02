public class Policy
{
   private int policyNumber;
   private String providerName;
   private String firstName;
   private String lastName;
   private int age;
   private String smokingStatus;
   private double height;
   private double weight;

   public Policy()
   {
      policyNumber = 0;
      providerName = "";
      firstName = "";
      lastName = "";
      age = 0;
      smokingStatus = "";
      height = 0;
      weight = 0;
   }

   public Policy(int pNum, String pName, String fName,
                 String lName, int pAge, String smoke,
                 double pHeight, double pWeight)
   {
      policyNumber = pNum;
      providerName = pName;
      firstName = fName;
      lastName = lName;
      age = pAge;
      smokingStatus = smoke;
      height = pHeight;
      weight = pWeight;
   }

   public int getPolicyNumber()
   {
      return policyNumber;
   }

   public String getProviderName()
   {
      return providerName;
   }

   public String getFirstName()
   {
      return firstName;
   }

   public String getLastName()
   {
      return lastName;
   }

   public int getAge()
   {
      return age;
   }

   public String getSmokingStatus()
   {
      return smokingStatus;
   }

   public double getHeight()
   {
      return height;
   }

   public double getWeight()
   {
      return weight;
   }

   public void setPolicyNumber(int pNum)
   {
      policyNumber = pNum;
   }

   public void setProviderName(String pName)
   {
      providerName = pName;
   }

   public void setFirstName(String fName)
   {
      firstName = fName;
   }

   public void setLastName(String lName)
   {
      lastName = lName;
   }

   public void setAge(int pAge)
   {
      age = pAge;
   }

   public void setSmokingStatus(String smoke)
   {
      smokingStatus = smoke;
   }

   public void setHeight(double pHeight)
   {
      height = pHeight;
   }

   public void setWeight(double pWeight)
   {
      weight = pWeight;
   }

   public double calculateBMI()
   {
      return (weight * 703) / (height * height);
   }

   public double calculatePolicyPrice()
   {
      double price = 600;

      if (age > 50)
         price += 75;

      if (smokingStatus.equalsIgnoreCase("smoker"))
         price += 100;

      if (calculateBMI() > 35)
         price += (calculateBMI() - 35) * 20;

      return price;
   }
 }