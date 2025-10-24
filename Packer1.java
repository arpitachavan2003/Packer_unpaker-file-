import java.io.*;
import java.util.*;

class Packer1
{
    public static void main(String arg[]) 
    {
        byte Buffer[] = new byte[1024];
        int iRet = 0;
        boolean bRet;
        int PackCount = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("----------------- Packer Unpacker ------------------\n");

        System.out.println("Packing activity of the application is started...\n");

        System.out.println("Enter the name of folder which contains the files that you want to pack: ");
        String FolderName = sobj.nextLine();

        File fobj = new File(FolderName);
        String Header = null;

        System.out.println("\nEnter the name of packed file that you want to create: ");
        String PackFile = sobj.nextLine();

        try
        {
            File Packobj = new File(PackFile);
            bRet = Packobj.createNewFile();
            if(bRet == false)
            {
                System.out.println("Unable to create file.");
                sobj.close();
                return;
            }

            System.out.println("\nPacked file gets successfully created...");

            FileOutputStream outobj = new FileOutputStream(Packobj);

            bRet = fobj.isDirectory();
            if(bRet == true)
            {
                File list[] = fobj.listFiles();

                System.out.println("\nTotal number of files found in the directory are: " +list.length);

                for(int i = 0; i < list.length; i++)
                {
                    if((list[i].getName()).endsWith(".txt"))
                    {
                        Header = list[i].getName()+ " " + list[i].length();
                        for(int j = Header.length(); j < 100; j++)
                        {
                            Header = Header + " ";
                        }

                        byte bHeader[] = Header.getBytes();
                        outobj.write(bHeader, 0, bHeader.length);

                        FileInputStream inobj = new FileInputStream(list[i]);

                        // Loop to write data
                        while((iRet = inobj.read(Buffer)) != -1)
                        {
                            outobj.write(Buffer,0,iRet);
                        }

                        System.out.println("File successfully packed with name: "+list[i].getName());
                        inobj.close();
                        PackCount++;
                    }
                }
                System.out.println("\n---------------Packing Summary--------------------------");
                System.out.println("Total number of files scanned: "+ list.length);
                System.out.println("Total number of files packed: "+ PackCount);

                System.out.println("\n...Thank you for using Packer Unpacker...");
            }
            outobj.close();
        }
        catch(Exception iobj)
        {
            System.out.println("Exception occured: "+iobj);
        }

        sobj.close();
    }   
}
