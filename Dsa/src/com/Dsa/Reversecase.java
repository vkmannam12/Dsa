
package com.Dsa;

public class Reversecase {
	public ListNode reversing(ListNode head)
	{
		if(head==null);
		{
			return null;
			
		}
		if( head.next==null)
		{
			return head;
		}
		ListNode preNode=null;
		ListNode curnode=head;
		
		while(curnode!=null)
		{
			ListNode nextNode=curnode.next;
			ListNode curnode=head;
			
			while(curnode!=null)
			{
				ListNode nextNode=curnode.next;
				curnode.next=preNode;
				preNode=curnode;
				curnode=nextNode;
				
			}
			head=preNode;
			return head;
		}
		public void traverse(ListNode head)
		{
			ListNode temp= head;
			while(temp!=null)
			{
				System.out.print(temp.val+"");
				temp=temp.next;
			}
		}
		public static void main(String[]args) {
			
			ListNode l1= new ListNode(4);
			ListNode l2= new ListNode(6);
			ListNode l3= new ListNode(8);
			
		}
	}

}
