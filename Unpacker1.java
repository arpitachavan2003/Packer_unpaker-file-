// Unpacking of first file and its data

import java.io.*;
import java.util.*;

class Unpacker1
{
    public static void main(String arg[]) 
    {
        Scanner sobj = new Scanner(System.in);
        byte Header[] = new byte[100];
        int iRet = 0;
        String HeaderStr;
        String Tokens[];
        int iCount = 0;

        System.out.println("----------------- Packer Unpacker ------------------\n");

        System.out.println("Unpacking activity of the application is started...\n");

        System.out.println("Enter the file name which contains the packed data: ");
        String PackFile = sobj.nextLine();

        try
        {
            File Packobj = new File(PackFile);

            FileInputStream inobj = new FileInputStream(Packobj);

            while((iRet = inobj.read(Header, 0, 100)) > 0)

            {
                HeaderStr = new String(Header);
                System.out.println(HeaderStr);

                Tokens = HeaderStr.split(" ");

                File newfileobj = new File(Tokens[0]);
                newfileobj.createNewFile();

                FileOutputStream outobj = new FileOutputStream(newfileobj);
                int FileSize = Integer.parseInt(Tokens[1]); 
                byte Buffer[] = new byte[FileSize];

                inobj.read(Buffer, 0, FileSize);
                outobj.write(Buffer, 0, FileSize);

                System.out.println("File successfully extracted with name: " + Tokens[0]);
                iCount++;

                outobj.close();
            }

            System.out.println("\n--------------Unpacking Summary--------------------------");
            System.out.println("Total number of files extracted: "+ iCount);

            System.out.println("\n...Thank you for using Packer Unpacker...");
            inobj.close();
        }
        catch(Exception obj)
        {
            System.out.println("Exception occured: "+obj);
        }

        sobj.close();
    }   
}
