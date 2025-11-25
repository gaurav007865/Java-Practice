import java.util.Scanner;

public class Main 
{

	public static void main(String[] args) 
	{	int choice,choice1,choice2,choice3,choice4,choice5,choice6,choice7,choice8,choice9;
		int Limit=500,x=0,n=1,f=0,f2=0,f3=0,f4=0,f5=0,f6=0,f7=0,f8=0,f9=0,f10=0;
		int X=0,N=1;
		int xX=0,nN=1;
		int Xx=0,Nn=1;
		String ID,Pass;
		String L_username,L_password;
		String U_ID,U_Password;//Update
		String D_ID,D_Pass;//Delate
		String d_id,d_pass;
		String S_ID,S_Pass;//Salary
		String R_ID;//Result
		String T_ID,T_Pass;
		//Registration Auto generation
		String generate="Not Set Yet";
		String Company="AST";
		int Increase=100;
		boolean b=true;
		///Auto Generate Roll Number
		String Ast[]=new String[Limit];
		String Comp="AST";
		int Incr=100;
		
		
	Scanner s = new Scanner(System.in);
	Mystudent my[]=new Mystudent[Limit];
	Operation op[]=new Operation[Limit];
	Student st=new Student();
	Teacher te[]=new Teacher[Limit];
		do
		{
			Student.menu();
			choice=Integer.parseInt(s.nextLine());
			
			switch(choice)
			{
			case 1:
				System.out.println("|| ADMIN PORTAL ||");
				
//Admin Portal Sub cases=login,registration
				do
				{
					Student.Aportal();
					choice1=Integer.parseInt(s.nextLine());
					switch(choice1)
					{
					case 1:
						f=0;
						System.out.println("|| LOGIN ||");
						System.out.println("Enter Username: ");
						L_username=s.nextLine();
						System.out.println("Enter Password: ");
						L_password=s.nextLine();
						
						
						
						for(int j=0;j<x;j++)
						{
						System.out.println("Mera : "+op[j].username+" "+op[j].password);
						System.out.println("Raju : "+L_username+" "+L_password);
						if(L_username.equals(op[j].username))
						{
							if(L_password.equals(op[j].password))
							{
								System.out.println("Login Successfully...");
								System.out.println("Welcome "+op[j].name);
//Admin portal Subcases
								do
								{
									Student.Adminportal();
									
									choice2=Integer.parseInt(s.nextLine());
									
									switch(choice2)
									{
									case 1:
										System.out.println("|| Teacher Account ||");
//Teacher Section Sub Cases
										do
										{
											Teacher.Teachersection();
											choice3=Integer.parseInt(s.nextLine());
											switch(choice3)
											{
											case 1:
												System.out.println("|| ADD ||");
												for(int k=X;k<X+N;k++)
												{
													te[k]=new Teacher();
													te[k].Add();
													te[k].Salary();
													System.out.println("ok..Task complete!");
												}
												X=X+N;
												break;
											case 2:
											
												System.out.println("|| UPDATE ||");
												System.out.println("Enter ID: ");
												ID=s.nextLine();
												System.out.println("Enter Password: ");
												Pass=s.nextLine();
												for(int m=0;m<X;m++)
												{
												if(ID.equals(te[m].id))
												{
													if(Pass.equals(te[m].password))
													{
														Teacher.Upcase();
														te[m].update();	
													}
													else
													{
														System.out.println("Invalid..!");
													}
													
												}
												
												
												}
												break;
											case 3:
												
												System.out.println("|| DELETE ||");
												System.out.println("Enter ID: ");
												D_ID=s.nextLine();
												System.out.println("Enter Password: ");
												D_Pass=s.nextLine();
												for(int p=0;p<X;p++)
												{
													if(D_ID.equals(te[p].id))
													{
														if(D_Pass.equals(te[p].password))
														{
															te[p].id=te[p].password=te[p].name=null;//te[p].subject=null;
															te[p].salary=te[p].student=0;
														}
														else
														{
															System.out.println("Invalid Password..!");
														}
													}
													
												}
												
												break;
											case 4:
											
												System.out.println("|| SHOW ||");
												System.out.println("Enter ID: ");
												ID=s.nextLine();
												System.out.println("Enter Password: ");
												Pass=s.nextLine();
												for(int nn=0;nn<X;nn++)
												{
													
													if(ID.equals(te[nn].id))
													{
														if(Pass.equals(te[nn].password))
														{
															te[nn].show();
														}
														else
														{
															System.out.println("Invalid Password..!");
														}
														
													}
													
													
													
												}
												break;
											case 5:
												
												System.out.println("|| SALARY ||");
												System.out.println("Enter ID: ");
												S_ID=s.nextLine();
												System.out.println("Enter Password: ");
												S_Pass=s.nextLine();

												for(int o=0;o<X;o++)
												{
													if(S_ID.equals(te[o].id))
													{
														if(S_Pass.equals(te[o].password))
														{
															te[o].Salary();
															break;
														}
														
													}
												
													
													
												}
												
												break;
											case 6:
												System.out.println("|| SHOW All teacher ||");
												for(int p=0;p<X;p++)
												{
													te[p].show();
													System.out.println();
												}
												break;
											case 0:
												System.out.println("Backed To MainMenu...");
												break;
												
												
											default:
													System.out.println("Invalid..!");
													break;
											
										
												
											}
											
										}while(choice3!=0);
										
										
										break;
									case 2:
									
										System.out.println("|| Student Account ||");
										
///Student Account: 										
										do
										{
											Mystudent.menu();
											choice4=Integer.parseInt(s.nextLine());
											switch(choice4)
											{
											case 1:
												System.out.println("||--ADD--||");
												for(int ii=xX;ii<xX+nN;ii++)
												{
													
													my[ii]=new Mystudent();
													System.out.println(">>Add Student");
													Ast[ii]=Comp+Incr;
													if(my[ii].ID!=null)
													{
														System.out.println("Your Roll : "+Ast[ii]);	
													}
													my[ii].Add();
													Incr++;
												}
												xX=xX+nN;
												break;
											case 2:
												System.out.println("||--UPDATE--||");//U_ID,U_Password
												System.out.println("Enter ID : ");
												U_ID=s.nextLine();
												System.out.println("Enter Password : ");
												U_Password=s.nextLine();
												for(int jj=0;jj<xX;jj++)
												{
													if(U_ID.equals(my[jj].ID))
													{
														if(U_Password.equals(my[jj].Password))
														{
															Mystudent.menu2();
															my[jj].Update();
														}
													}
													
												}
												
												
												break;
											case 3:
												System.out.println("||--DELETE--||");
												
												System.out.println("Enter ID : ");
												d_id=s.nextLine();
												System.out.println("Enter Password : ");
												d_pass=s.nextLine();
												for(int kk=0;kk<xX;kk++)
												{
													if(d_id.equals(my[kk].ID))
													{
														if(d_pass.equals(my[kk].Password))
														{
															my[kk].ID=my[kk].Password=my[kk].Name=my[kk].S_Name=my[kk].F_Name=my[kk].C_Name=null;
															Ast[kk]=null;
															System.out.println("Deleted Successfully..!");
														}
													}
													
												}
												
												break;
											case 4:
												System.out.println("||--SHOW--||");
												for(int kk=0;kk<xX;kk++)
												{
													System.out.println("Roll : "+Ast[kk]);
													my[kk].Show();
													System.out.println();
													
												}
												break;
											case 0:
												System.out.println("||--BACKED TO MAIN MENU--||");
												break;
												default:
													System.out.println("Invalid Choice..!");
													break;
													
												
											}
										}while(choice4!=0);
										
										break;
									case 3:
										System.out.println("|| Result ||");
										
										
										
										
//Result Portal								
										do
										{
											
										
										Mystudent.Result_Menu();
										choice5=Integer.parseInt(s.nextLine());
//Result Portal Sub Cases				//
										switch(choice5)
										{
										case 1:
											System.out.println("--Search--");
											System.out.println("Enter Student ID : ");
											R_ID=s.nextLine();
											for(int ll=0;ll<xX;ll++)
											{	
												if(R_ID.equals(my[ll].ID))
												{
													System.out.println("************************RESULT **************************");
													System.out.println("COLLEGE: Asterisc Higher Univercity, Nagpur");
													System.out.println("NAME: "+my[ll].Name+"  Father Name: "+my[ll].F_Name);
													System.out.println("ROLL NUMBER : "+Ast[ll]);
													System.out.println("----------------------------------------------------------");
													System.out.println(" SUBJECTS      INTERNAL      ON PAPER               TOTAL ");
													System.out.println("----------------------------------------------------------");
													
													System.out.println("MA-102\t\t"+te[ll].internal+"\t\t"+te[ll].external+"\t\t"+(te[ll].internal+te[ll].external));
													System.out.println("EN-102\t\t"+te[ll].internal+"\t\t"+te[ll].external+"\t\t"+(te[ll].internal+te[ll].external));
													System.out.println("CS-111\t\t"+te[ll].internal+"\t\t"+te[ll].external+"\t\t"+(te[ll].internal+te[ll].external));
													System.out.println("HS-107\t\t"+te[ll].internal+"\t\t"+te[ll].external+"\t\t"+(te[ll].internal+te[ll].external));
													System.out.println("MT-101\t\t"+te[ll].internal+"\t\t"+te[ll].external+"\t\t"+(te[ll].internal+te[ll].external));
													
													
													
													
												}
											}
											break;
										case 2:
											System.out.println("||--SHOW--||");
											System.out.println("Work not Complete..!");
											break;
										case 3:
											System.out.println("||--EDIT--||");
											System.out.println("Work not Complete..!");
											break;
										case 0:
											System.out.println("LOGGED-OUT");
											break;
											default:
												System.out.println("Invalid Choice..!");
												break;
										}
									}while(choice5!=0);
									
										break;
									case 0:
										System.out.println("|| LOGGED-OUT ||");
										break;
										default:
											System.out.println("Invalid..!");
											break;
									
									}
								}while(choice2!=0);
								
								
							}
							else
							{
								System.out.println("Invalid Password..!");
							}
						break;	
						}
						else
						{
							f++;
							//
						}
						
						
						if(x==f)
						{
							System.out.println("Invalid Username..!");	
						}
						
					}
						
						break;
					case 2:
						System.out.println("|| REGISTRATION ||");											
						for(int i=x;i<x+n;i++)
						{
							
							op[i]=new Operation();
							op[i].Registration();
							
						}
						x=x+n;
						break;
					case 0:
						System.out.println("|| BACKED TO MAIN MENU ||");
						break;
						default:
							System.out.println("Invalid Input..!");
							break;
							
					}	
				}while(choice1!=0);
				

				break;
			
			case 2:
				System.out.println("||--TEACHER PORTAL--||");
				do{
				Student.Aportal();
				choice6=Integer.parseInt(s.nextLine());
				switch(choice6)
				{
				case 1:
					System.out.println("||--LOGIN--||");
					System.out.println("Enter ID : ");
					T_ID=s.nextLine();
					System.out.println("Enter Password : ");
					T_Pass=s.nextLine();
					for(int j=0;j<X;j++)
					{	
						if(T_ID.equals(te[j].id) )
						{	
							if(T_Pass.equals(te[j].password) )
							{	
//Teacher Portal Login								
								System.out.println("Login Successfull...");
								System.out.println(">>Welcome Teacher ! "+te[j].name);
								System.out.println("Subject : "+te[j].T_Subject);
								
//Teacher Portal Sub Cases
								do
								{
								Teacher.After_Login();
								choice7=Integer.parseInt(s.nextLine());
//Select Subject  Cases	Start						
								switch(choice7)
								{
								case 1:
									System.out.println("||--Select Subject--||");
									Teacher.subjects();
									choice8=Integer.parseInt(s.nextLine());
									switch(choice8)
									{
									case 1:
										
										if(f6==0)
										{
											System.out.println("1) MA-102 ");
											te[j].subject("MA-102");
											b=false;
										}
										else
										{
											System.out.println("Subject Not Available");
										}
										
										f6=1;
										break;
									case 2:
										
										if(f7==0)
										{
											System.out.println(" 2) EN-102");
											te[j].subject("EN-102");
											b=false;
										}
										else
										{
											System.out.println("Subject Not Available");
										}
										f7=1;
										break;
									case 3:
									
										if(f8==0)
										{
											System.out.println(" 3) CS-111");
											te[j].subject("CS-111");
											b=false;
										}
										else
										{
											System.out.println("Subject Not Available");
										}
										
										f8=1;
										break;
									case 4:
										
										if(f9==0)
										{
											System.out.println(" 4) HS-107");
											te[j].subject("HS-107");
											b=false;
										}
										else
										{
											System.out.println("Subject Not Available");
										}
										
										f9=1;
										break;
									case 5:
										
										
										if(f10==0)
										{
											System.out.println("5) MT-101");
											te[j].subject("MT-101");	
											b=false;
										}	
									else
										{
											System.out.println("Subject Not Available");
										}
										f10=1;
										break;
									default:
										System.out.println("Invalid Choice..!");
										break;
										
									}
									
//Select Subject  Cases	End								
																	
									break;
								case 2:
									System.out.println("||--Add Marks--||");
//ADD Marks ---
									
									
//Add Marks Sub Cases---				
									do
									{
									Teacher.Add_Marks_Menu();
									choice9=Integer.parseInt(s.nextLine());
									switch(choice9)
									{
									case 1:
										
										System.out.println("||--ADD--||");
										System.out.println("SUBJECT : "+te[j].T_Subject);
										System.out.println(":: ADD MARKS ::");
										for(int i1=0;i1<xX;i1++)
										{
											
											//te[i1]=new Teacher();
											te[i1].Add_Marks();
											
										}
										
										
										
										
										
										
										
										break;
									case 2:
										System.out.println("||--Update--||");
										
										
										break;
									case 0:
										System.out.println("Backed to Main Menu");
										break;
										default:
											System.out.println("Invalid Choice..!");
											break;
									}
									
								}while(choice9!=0);
									
									
									
									
									
									break;
								case 3:
									System.out.println("||--Result--||");
									break;
								case 0:
									System.out.println("Logged Out..!");
									break;
									default:
										System.out.println("Invalid Choice..!");
										break;
								}
							}while(choice7!=0);
								
							}
						}
					}
					
					break;
				case 2:
					System.out.println("||--REGISTRATION--||");
					for(int i=X;i<X+N;i++)
					{			 
								
						te[i]=new Teacher();
						generate=Company+Increase;
						System.out.println("Your ID : "+generate);
						te[i].Add();
						Increase++;
						
					}
					X=X+N;
					break;
				case 0:
					System.out.println("BACKED TO LOGIN...!");
					break;
				default:
					System.out.println("Invalid Choice..!");
					break;
				
				
				}
				}while(choice6!=0);
				break;
				
				
				
				
////Current Work..!	
///Main Student Portal
			case 3:
				System.out.println("|| STUDENT PORTAL ||");
//Current Work Start...!	
				
			
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
////Current Work End...!
				break;
			case 4:
				System.out.println("|| RESULT PORTAL ||");
				break;
			case 5:
				System.out.println("Genrating 1 Admin...");
				op[x]=new Operation();
				op[x].setData();
				System.out.println("Genrating 5 Teacher...");
				for(int q=0;q<5;q++)
				{
					te[q]=new Teacher(q);
				}
				System.out.println("Genrating 5 Student...");
				for(int q=0;q<5;q++)
				{
					my[q]=new Mystudent(q);
				}
				
				x++;
				X=xX=5;
				
				break;
			default:
				System.out.println("Invalid Input...");
				break;
					
			}
			
			
		}while(choice!=0);
		
	}

}