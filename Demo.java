import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Demo
{
   public static void main(String[] args) throws IOException
   {
ArrayList<Policy> policies = new ArrayList<Policy>();

File file = new File("PolicyInformation.txt");
Scanner inputFile = new Scanner(file);

while (inputFile.hasNext())
{
   int policyNumber = inputFile.nextInt();
   inputFile.nextLine();

   String providerName = inputFile.nextLine();
   String firstName = inputFile.nextLine();
   String lastName = inputFile.nextLine();

   int age = inputFile.nextInt();
   inputFile.nextLine();

   String smokingStatus = inputFile.nextLine();

   double height = inputFile.nextDouble();
   double weight = inputFile.nextDouble();

   Policy policy = new Policy(policyNumber,
                              providerName,
                              firstName,
                              lastName,
                              age,
                              smokingStatus,
                              height,
                              weight);

   policies.add(policy);
}

inputFile.close();

int smokers = 0;
int nonSmokers = 0;

for (Policy policy : policies)
{
   System.out.println("Policy Number: " +
                      policy.getPolicyNumber());
   System.out.println();

   System.out.println("Provider Name: " +
                      policy.getProviderName());
   System.out.println();

   System.out.println("Policyholder's First Name: " +
                      policy.getFirstName());
   System.out.println();

   System.out.println("Policyholder's Last Name: " +
                      policy.getLastName());
   System.out.println();

   System.out.println("Policyholder's Age: " +
                      policy.getAge());
   System.out.println();

   System.out.println(
      "Policyholder's Smoking Status (smoker/non-smoker): "
      + policy.getSmokingStatus());
   System.out.println();

   System.out.printf(
      "Policyholder's Height: %.1f inches%n",
      policy.getHeight());
   System.out.println();

   System.out.printf(
      "Policyholder's Weight: %.1f pounds%n",
      policy.getWeight());
   System.out.println();

   System.out.printf(
      "Policyholder's BMI: %.2f%n",
      policy.calculateBMI());
   System.out.println();

   System.out.printf(
      "Policy Price: $%.2f%n",
      policy.calculatePrice());
   System.out.println();
   System.out.println();

   if (policy.getSmokingStatus()
             .equalsIgnoreCase("smoker"))
   {
      smokers++;
   }
   else
   {
      nonSmokers++;
   }
}

System.out.println(
   "The number of policies with a smoker is: "
   + smokers);

System.out.println(
   "The number of policies with a non-smoker is: "
   + nonSmokers);
   }
}