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

   /**
      No-arg constructor.
   */
   public Policy()
   {
      policyNumber = 0;
      providerName = "";
      firstName = "";
      lastName = "";
      age = 0;
      smokingStatus = "";
      height = 0.0;
      weight = 0.0;
   }

   /**
      Constructor.
      @param policyNumber The policy number.
      @param providerName The provider name.
      @param firstName The policyholder's first name.
      @param lastName The policyholder's last name.
      @param age The policyholder's age.
      @param smokingStatus The policyholder's smoking status.
      @param height The policyholder's height in inches.
      @param weight The policyholder's weight in pounds.
   */
   public Policy(int policyNumber, String providerName, String firstName, String lastName,
                 int age, String smokingStatus, double height, double weight)
   {
      this.policyNumber = policyNumber;
      this.providerName = providerName;
      this.firstName = firstName;
      this.lastName = lastName;
      this.age = age;
      this.smokingStatus = smokingStatus;
      this.height = height;
      this.weight = weight;
   }

   /**
      Gets the policy number.
      @return The policy number.
   */
   public int getPolicyNumber()
   {
      return policyNumber;
   }

   /**
      Gets the provider name.
      @return The provider name.
   */
   public String getProviderName()
   {
      return providerName;
   }

   /**
      Gets the first name.
      @return The policyholder's first name.
   */
   public String getFirstName()
   {
      return firstName;
   }

   /**
      Gets the last name.
      @return The policyholder's last name.
   */
   public String getLastName()
   {
      return lastName;
   }

   /**
      Gets the age.
      @return The policyholder's age.
   */
   public int getAge()
   {
      return age;
   }

   /**
      Gets the smoking status.
      @return The policyholder's smoking status.
   */
   public String getSmokingStatus()
   {
      return smokingStatus;
   }

   /**
      Gets the height.
      @return The policyholder's height.
   */
   public double getHeight()
   {
      return height;
   }

   /**
      Gets the weight.
      @return The policyholder's weight.
   */
   public double getWeight()
   {
      return weight;
   }

   /**
      Calculates the BMI.
      @return The policyholder's BMI.
   */
   public double calculateBMI()
   {
      return (weight * 703) / (height * height);
   }

   /**
      Calculates the policy price.
      @return The policy price.
   */
   public double calculatePrice()
   {
      double price = 600.00;

      if (age > 50)
      {
         price += 75.00;
      }

      if (smokingStatus.equalsIgnoreCase("smoker"))
      {
         price += 100.00;
      }

      if (calculateBMI() > 35)
      {
         price += (calculateBMI() - 35) * 20;
      }

      return price;
   }
}