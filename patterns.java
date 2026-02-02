package com.varun.learning;

//import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

public class patterns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int n=5;
//		 arrow_patterm( n);
//		 primid_pattern(n);
//		 space_pattern(n);
//		 sand_clock_pattern(n);
//		 hollow_square(n);
//		 hollow_triangle(n);
//		 diamond_pattern(n);
//		 butterfly_pattern(n);
//		 number_prymid(n);
//		 diamond_number_pattern(n);
		 number_square(n);
	}
	static void arrow_patterm(int n)
	{
		for (int row =1;row<=2 * n -1 ;row++,System.out.print("\n") )
	    {
	    	int totalcols=row > n ? 2*n-row : row;
	      for (int col =1;col<=totalcols ;col++ ) 
	      {
		  System.out.print("*");  
		  }  
	    }
	}
	
	static void primid_pattern(int n)
	{
		for (int row = 1; row <=n; row++,System.out.print("\n")) {
			for(int space=1;space<n-row+1;space++)
			{
				System.out.print(" ");
			}
			for(int col2=1;col2<=2*row-1;col2++)
			{
				System.out.print("*");
			}
		}
	}
	static void space_pattern(int n)
	{
		for(int row =1;row<=n;row++,System.out.print("\n"))
		{
			for(int space=1;space<n-row+1;space++)
			{
				System.out.print(" ");
			}
			for(int col =1;col<=row;col++) 
			{
				System.out.print("*");
			}
		}
	}
	static void sand_clock_pattern(int n)
	{
	    for (int row = 1; row <= 2 * n - 1; row++, System.out.println()) 
	    {
	        int spaces = row <= n ? row - 1 : 2 * n - row - 1;
	        int stars  = row <= n ? n - row + 1 : row - n + 1;

	        for (int s = 1; s <= spaces; s++) 
	        {
	            System.out.print(" ");
	        }
	        
	        for (int st = 1; st <= 2*stars-1; st++) 
	        {
	            System.out.print("*");
	        }
	    }
	}
	static void hollow_square (int n)
	{
		for(int row=1;row <=n;row++,System.out.print("\n"))
		{
			for(int col =1;col<=n;col++)
			{
				if(row==1 || col==1 || row ==n || col==n)
				System.out.print("*");
				else
					System.out.print(" ");
			}
		}
		
	}

	static void hollow_triangle(int n)
	{
		for (int row = 1; row <=n; row++,System.out.print("\n")) {
			for(int space=1;space<n-row+1;space++)
			{
				System.out.print(" ");
			}
			for(int col=1;col<=2*row-1;col++)
			{
				if(row==n || col==1 || col == 2 * row - 1)
				System.out.print("*");
				else
					System.out.print(" ");
			}
		}
	}
	static void diamond_pattern(int n)
	{
		for (int row = 1; row <= 2 * n - 1; row++, System.out.println())
	    {
	        int spaces = row <= n ? n - row : row - n;
	        int stars  = row <= n ? row : 2 * n - row;

	        for (int s = 1; s <= spaces; s++)
	        {
	            System.out.print(" ");
	        }

	        for (int col = 1; col <= 2 * stars - 1; col++)
	        {
	        	if(col==1|| col ==2*stars-1)
	            System.out.print("*");
	        	else
	        		System.out.print(" ");
	        }
	    }
	}
	
	static void butterfly_pattern(int n)
	{
	    // Upper half
	    for (int row = 1; row <= n; row++)
	    {
	        // Left stars
	        for (int j = 1; j <= row; j++)
	            System.out.print("*");

	        // Middle spaces
	        for (int s = 1; s <= 2 * (n - row); s++)
	            System.out.print(" ");

	        // Right stars
	        for (int j = 1; j <= row; j++)
	            System.out.print("*");

	        System.out.println();
	    }

	    // Lower half
	    for (int row = n - 1; row >= 1; row--)
	    {
	        // Left stars
	        for (int j = 1; j <= row; j++)
	            System.out.print("*");

	        // Middle spaces
	        for (int s = 1; s <= 2 * (n - row); s++)
	            System.out.print(" ");

	        // Right stars
	        for (int j = 1; j <= row; j++)
	            System.out.print("*");

	        System.out.println();
	    }
	}
	
	static void number_prymid(int n)
	{
		for(int row =1;row<=n;row++,System.out.print("\n"))
		{
			for(int space =1 ;space<n-row+1;space++)
			{
				System.out.print(" ");
			}
			for(int col=row;col>=1;col--)
			{
				System.out.print(col);
			}
			for(int col =2 ;col<=row;col++)
			{
				System.out.print(col);
			}
			
		}
	}
	
	static void diamond_number_pattern(int n)
	{
	    for (int row = 1; row <= 2 * n - 1; row++, System.out.println())
	    {
	        int c = row > n ? 2 * n - row : row;

	        for (int space = 1; space <= n - c; space++)
	        {
	            System.out.print(" ");
	        }

	        for (int col = c; col >= 1; col--)
	        {
	            System.out.print(col);
	        }
	        for (int col = 2; col <= c; col++)
	        {
	            System.out.print(col);
	        }
	    }
	}
	static void number_square(int n) {
	    int size = 2 * n - 1; // Total size of the square
	    for (int row = 0; row < size; row++) {
	        for (int col = 0; col < size; col++) {
	            int value = n - Math.min(Math.min(row, col), Math.min(size - 1 - row, size - 1 - col));
	            System.out.print(value + " ");
	        }
	        System.out.println();
	    }
	}


}




