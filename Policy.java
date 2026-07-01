public class Policy
{
   private int policyNumber;
   private String providerName;
   private PolicyHolder policyHolder;

   private static int policyCount = 0;

   /**
      No-arg constructor.
   */
   public Policy()
   {
      policyNumber = 0;
      providerName = "";
      policyHolder = new PolicyHolder();
      policyCount++;
   }

   /**
      Constructor.
      @param policyNumber The policy number.
      @param providerName The provider name.
      @param policyHolder The policy holder.
   */
   public Policy(int policyNumber, String providerName, PolicyHolder policyHolder)
   {
      this.policyNumber = policyNumber;
      this.providerName = providerName;

      // Make a copy of the PolicyHolder for security
      this.policyHolder = new PolicyHolder(
         policyHolder.getFirstName(),
         policyHolder.getLastName(),
         policyHolder.getAge(),
         policyHolder.getSmokingStatus(),
         policyHolder.getHeight(),
         policyHolder.getWeight());

      policyCount++;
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
      Gets the policy holder.
      @return A copy of the policy holder.
   */
   public PolicyHolder getPolicyHolder()
   {
      return new PolicyHolder(
         policyHolder.getFirstName(),
         policyHolder.getLastName(),
         policyHolder.getAge(),
         policyHolder.getSmokingStatus(),
         policyHolder.getHeight(),
         policyHolder.getWeight());
   }

   /**
      Gets the number of Policy objects created.
      @return The number of Policy objects.
   */
   public static int getPolicyCount()
   {
      return policyCount;
   }

   /**
      Calculates the policy price.
      @return The policy price.
   */
   public double calculatePrice()
   {
      double price = 600.00;

      if (policyHolder.getAge() > 50)
      {
         price += 75.00;
      }

      if (policyHolder.getSmokingStatus().equalsIgnoreCase("smoker"))
      {
         price += 100.00;
      }

      if (policyHolder.calculateBMI() > 35)
      {
         price += (policyHolder.calculateBMI() - 35) * 20;
      }

      return price;
   }

   /**
      Returns the policy information.
      @return A formatted string.
   */
   public String toString()
   {
      return "Policy Number: " + policyNumber +
             "\n\nProvider Name: " + providerName +
             "\n\n" + policyHolder.toString() +
             "\nPolicy Price: $" + String.format("%.2f", calculatePrice());
   }
}