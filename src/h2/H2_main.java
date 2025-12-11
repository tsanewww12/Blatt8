package h2;

public class H2_main {

	public static void main(String[] args) {
		SimpleList myList = new SimpleList();
		myList.append(12);
		myList.append(45);
		myList.append(66);
		myList.append(12);
		myList.append(45);
		myList.append(60);
		myList.insertAfter(45,4);
		myList.findFirst(45);
		myList.delete(45);

	}

}
class Node
{
	Node next;
	int value;
	public Node(int value)
	{
		this.value=value;
		this.next = null;
	}

}
class SimpleList
{
	Node head;
	public SimpleList()
	{
		head=new Node(Integer.MIN_VALUE);
		head.next=null;
	}
	public Node getFirst()
	
	{
		if (head.next == null) {
	        return null;      
	    }
	    return head.next;  
	}
	public Node getLast()
	{
		Node current = head.next;
		if (current == null) {
	        return null;      
	    }
		else {
		while(current.next!=null)
		{
			current=current.next;
		}
		return current;
		}
	}
	public void append(int newValue) {
	    Node newNode = new Node(newValue);  
	    if (head.next == null) {
	        head.next = newNode;
	        return;
	    }
        Node current = head.next;
	    while (current.next != null) {
	        current = current.next;
	    }
	    current.next = newNode;
	}
	public Node findFirst(int value) {
	    Node current = head.next;  

	    while (current != null) {
	        if (current.value == value) {
	            return current;  
	        }
	        current = current.next;
	    }

	    return null; 
	}
	public boolean  insertAfter(int preValue, int newValue) 
	{
		Node current=head.next;
		
		while(current!=null)
		{
			if(current.value==preValue)
			{
				Node newNode = new Node(newValue);
				newNode.next = current.next;  
	            current.next = newNode;
				return true;
			}
			current=current.next;
		}
		return false;
	}
	public boolean delete(int value)
	{
		Node current=head.next;
		Node previous=head;
		while(current !=null)
		{
			if(current.value==value)
			{
				
				previous.next = current.next;
				return true;
			}
			previous=current;
			current=current.next;
		}
		return false;
	}
	
	

	

}