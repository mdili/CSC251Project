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

         if (inputFile.hasNextLine())
         {
            inputFile.nextLine();
         }

         PolicyHolder holder = new PolicyHolder(firstName,
                                                lastName,
                                                age,
                                                smokingStatus,
                                                height,
                                                weight);

         Policy policy = new Policy(policyNumber,
                                    providerName,
                                    holder);

         policies.add(policy);
      }

      inputFile.close();

      int smokers = 0;
      int nonSmokers = 0;

      for (Policy policy : policies)
      {
         System.out.println(policy);
         System.out.println();

         if (policy.getPolicyHolder().getSmokingStatus().equalsIgnoreCase("smoker"))
         {
            smokers++;
         }
         else
         {
            nonSmokers++;
         }
      }

      System.out.println("There were " + Policy.getPolicyCount() + " Policy objects created.");
      System.out.println();

      System.out.println("The number of policies with a smoker is: " + smokers);
      System.out.println();

      System.out.println("The number of policies with a non-smoker is: " + nonSmokers);
   }
}