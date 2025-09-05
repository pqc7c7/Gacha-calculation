package lib280.list;


import lib280.base.BilinearIterator280;
import lib280.base.CursorPosition280;
import lib280.base.Pair280;
import lib280.exception.*;

/**	This list class incorporates the functions of an iterated 
	dictionary such as has, obtain, search, goFirst, goForth, 
	deleteItem, etc.  It also has the capabilities to iterate backwards 
	in the list, goLast and goBack. */
public class BilinkedList280<I> extends LinkedList280<I> implements BilinearIterator280<I>
{
	/* 	Note that because firstRemainder() and remainder() should not cut links of the original list,
		the previous node reference of firstNode is not always correct.
		Also, the instance variable prev is generally kept up to date, but may not always be correct.  
		Use previousNode() instead! */



	/**	Construct an empty list.
		Analysis: Time = O(1) */
	public BilinkedList280()
	{
		super();
	}

	/**
	 * Create a BilinkedNode280 this Bilinked list.  This routine should be
	 * overridden for classes that extend this class that need a specialized node.
	 * @param item - element to store in the new node
	 * @return a new node containing item
	 */
	protected BilinkedNode280<I> createNewNode(I item)
	{
		// TODO
		return new BilinkedNode280<I>(item);

		// This line is present only to prevent a compile error.  You should remove it before
		// completing this method.
	}

	/**
	 * Insert element at the beginning of the list
	 * @param x item to be inserted at the beginning of the list 
	 */
	public void insertFirst(I x) 
	{
		// TODO
		BilinkedNode280<I> newItem = createNewNode(x);
		((BilinkedNode280<I>)this.head).setPreviousNode(newItem);
		newItem.setNextNode(this.head);
		this.head = newItem;

		// If the cursor is at the first node, cursor predecessor becomes the new node.
		// We must not do this if the list is empty or the cursor ends up in the "after" position
		// instead of the "before" position.  This wouldn't be a big problem, but it's not
		// what one would intuitively expect.
		if( !this.isEmpty() && this.position == this.head ) this.prevPosition = newItem;

		// Special case: if the list is empty, the new item also becomes the tail.
		if( this.isEmpty() ) this.tail = newItem;
		this.head = newItem;
	}

	/**
	 * Insert element at the beginning of the list
	 * @param x item to be inserted at the beginning of the list 
	 */
	public void insert(I x) 
	{
		this.insertFirst(x);
	}

	/**
	 * Insert an item before the current position.
	 * @param x - The item to be inserted.
	 */
	public void insertBefore(I x) throws InvalidState280Exception {
		if( this.before() ) throw new InvalidState280Exception("Cannot insertBefore() when the cursor is already before the first element.");
		
		// If the item goes at the beginning or the end, handle those special cases.
		if( this.head == position ) {
			insertFirst(x);  // special case - inserting before first element
		}
		else if( this.after() ) {
			insertLast(x);   // special case - inserting at the end
		}
		else {
			// Otherwise, insert the node between the current position and the previous position.
			BilinkedNode280<I> newNode = createNewNode(x);
			newNode.setNextNode(position);
			newNode.setPreviousNode((BilinkedNode280<I>)this.prevPosition);
			prevPosition.setNextNode(newNode);
			((BilinkedNode280<I>)this.position).setPreviousNode(newNode);
			
			// since position didn't change, but we changed it's predecessor, prevPosition needs to be updated to be the new previous node.
			prevPosition = newNode;			
		}
	}
	
	
	/**	Insert x before the current position and make it current item. <br>
		Analysis: Time = O(1)
		@param x item to be inserted before the current position */
	public void insertPriorGo(I x) 
	{
		this.insertBefore(x);
		this.goBack();
	}

	/**	Insert x after the current item. <br>
		Analysis: Time = O(1) 
		@param x item to be inserted after the current position */
	public void insertNext(I x) 
	{
		if (isEmpty() || before())
			insertFirst(x); 
		else if (this.position==lastNode())
			insertLast(x); 
		else if (after()) // if after then have to deal with previous node  
		{
			insertLast(x); 
			this.position = this.prevPosition.nextNode();
		}
		else // in the list, so create a node and set the pointers to the new node 
		{
			BilinkedNode280<I> temp = createNewNode(x);
			temp.setNextNode(this.position.nextNode());
			temp.setPreviousNode((BilinkedNode280<I>)this.position);
			((BilinkedNode280<I>) this.position.nextNode()).setPreviousNode(temp);
			this.position.setNextNode(temp);
		}
	}

	/**
	 * Insert a new element at the end of the list
	 * @param x item to be inserted at the end of the list 
	 */
	public void insertLast(I x) 
	{
		// TODO
		BilinkedNode280<I> newItem = createNewNode(x);
		newItem.setNextNode(null);

		// If the cursor is after(), then cursor predecessor becomes the new node.
		// We don't want to do this if the list was empty, or the cursor unintuitively
		// ends up in the after position instead of the before position.
		if( !isEmpty() && this.after() ) this.prevPosition = newItem;

		// If list is empty, handle special case
		if( this.isEmpty() ) {
			this.head = newItem;
			this.tail = newItem;
		}
		else {
			this.tail.setNextNode(newItem);
			newItem.setPreviousNode((BilinkedNode280<I>) this.tail);
			this.tail = newItem;
		}

	}

	/**
	 * Delete the item at which the cursor is positioned
	 * @precond itemExists() must be true (the cursor must be positioned at some element)
	 */
	public void deleteItem() throws NoCurrentItem280Exception
	{
		// TODO
		if(!this.itemExists()) throw new NoCurrentItem280Exception("There is no item at the cursor to delete.");

		// If we are deleting the first item...
		if( this.position == this.head ) {
			// Handle the special case...
			this.deleteFirst();
			this.position = this.head;
		}
		else {
			// Set the previous node to point to the successor node.
			this.prevPosition.setNextNode(this.position.nextNode());

			// Reset the tail reference if we deleted the last node.
			if( this.position == this.tail ) {
				this.tail = this.prevPosition;
			}else {
				((BilinkedNode280<I>)this.position.nextNode()).setPreviousNode((BilinkedNode280<I>)this.prevPosition);
			}
			this.position = this.position.nextNode();
		}
	}

	
	@Override
	public void delete(I x) throws ItemNotFound280Exception {
		if( this.isEmpty() ) throw new ContainerEmpty280Exception("Cannot delete from an empty list.");

		// Save cursor position
		LinkedIterator280<I> savePos = this.currentPosition();
		
		// Find the item to be deleted.
		search(x);
		if( !this.itemExists() ) throw new ItemNotFound280Exception("Item to be deleted wasn't in the list.");

		// If we are about to delete the item that the cursor was pointing at,
		// advance the cursor in the saved position, but leave the predecessor where
		// it is because it will remain the predecessor.
		if( this.position == savePos.cur ) savePos.cur = savePos.cur.nextNode();
		
		// If we are about to delete the predecessor to the cursor, the predecessor 
		// must be moved back one item.
		if( this.position == savePos.prev ) {
			
			// If savePos.prev is the first node, then the first node is being deleted
			// and savePos.prev has to be null.
			if( savePos.prev == this.head ) savePos.prev = null;
			else {
				// Otherwise, Find the node preceding savePos.prev
				LinkedNode280<I> tmp = this.head;
				while(tmp.nextNode() != savePos.prev) tmp = tmp.nextNode();
				
				// Update the cursor position to be restored.
				savePos.prev = tmp;
			}
		}
				
		// Unlink the node to be deleted.
		if( this.prevPosition != null)
			// Set previous node to point to next node.
			// Only do this if the node we are deleting is not the first one.
			this.prevPosition.setNextNode(this.position.nextNode());
		
		if( this.position.nextNode() != null )
			// Set next node to point to previous node 
			// But only do this if we are not deleting the last node.
			((BilinkedNode280<I>)this.position.nextNode()).setPreviousNode(((BilinkedNode280<I>)this.position).previousNode());
		
		// If we deleted the first or last node (or both, in the case
		// that the list only contained one element), update head/tail.
		if( this.position == this.head ) this.head = this.head.nextNode();
		if( this.position == this.tail ) this.tail = this.prevPosition;
		
		// Clean up references in the node being deleted.
		this.position.setNextNode(null);
		((BilinkedNode280<I>)this.position).setPreviousNode(null);
		
		// Restore the old, possibly modified cursor.
		this.goPosition(savePos);
		
	}
	/**
	 * Remove the first item from the list.
	 * @precond !isEmpty() - the list cannot be empty
	 */
	public void deleteFirst() throws ContainerEmpty280Exception
	{
		// TODO
		if( this.isEmpty() ) throw new ContainerEmpty280Exception("Cannot delete an item from an empty list.");

		// If the cursor is on the second node, set the prev pointer to null.
		if( this.prevPosition == this.head ) this.prevPosition = null;
			// Otherwise, if the cursor is on the first node, set the cursor to the next node.
		else if (this.position == this.head )  this.position = this.position.nextNode();

		// If we're deleting the last item, set the tail to null.
		// Setting the head to null gets handled automatically in the following
		// unlinking.
		if( this.head == this.tail ) this.tail = null;

		// Unlink the first node.
		BilinkedNode280<I> oldhead = (BilinkedNode280<I>) this.head;
		this.head = this.head.nextNode();
		((BilinkedNode280<I>) this.head).setPreviousNode(null);
		oldhead.setNextNode(null);

	}

	/**
	 * Remove the last item from the list.
	 * @precond !isEmpty() - the list cannot be empty
	 */
	public void deleteLast() throws ContainerEmpty280Exception
	{
		// TODO
		// Special cases if there are 0 or 1 nodes.
		if( this.isEmpty() ) throw new ContainerEmpty280Exception("Cannot delete an item from an empty list.");
		else if( this.head != null && this.head == this.tail ) this.deleteFirst();
		else {
			// There are at least two nodes.

			// If the cursor is on the last node, we need to update the cursor.
			if( this.position == this.tail ) {
				if(prevPosition==head && position==tail){
					tail = head;
					position = head;
					prevPosition = null;
					this.head.nextNode = null;
					return;
				}
				// Find the node prior to this.position
				BilinkedNode280<I> newPrev = (BilinkedNode280<I>)this.head;
				while( newPrev.nextNode() != this.prevPosition)
					newPrev = (BilinkedNode280<I>) newPrev.nextNode();
				this.position = this.prevPosition;
				this.prevPosition = newPrev;
			}

			// 	Find the second-last node -- note this makes the deleteLast() algorithm O(n)
			BilinkedNode280<I> penultimate = (BilinkedNode280<I>) this.head;
			while(penultimate.nextNode() != this.tail) penultimate = (BilinkedNode280<I>) penultimate.nextNode();

			// If the cursor is in the after() position, then prevPosition
			// has to become the second last node.
			if( this.after() ) {
				this.prevPosition = penultimate;
			}

			// Unlink the last node.
			penultimate.setNextNode(null);
			this.tail = penultimate;
		}
	}

	
	/**
	 * Move the cursor to the last item in the list.
	 * @precond The list is not empty.
	 */
	public void goLast() throws ContainerEmpty280Exception
	{
		// TODO
		if( this.isEmpty() ) throw new ContainerEmpty280Exception("Cannot go any where in an empty list.");
		else {
			this.position = this.tail;
			this.prevPosition = ((BilinkedNode280<I>)this.position).previousNode();
		}
	}
  
	/**	Move back one item in the list. 
		Analysis: Time = O(1)
		@precond !before() 
	 */
	public void goBack() throws BeforeTheStart280Exception
	{
		// TODO
		//if is empty
		if( this.isEmpty() ) throw new ContainerEmpty280Exception("Cannot move item in an empty list.");
		//if is last
		else if (this.position == this.tail) System.out.println("Cannot go back anymore.");
		//if is head
		else if (this.position == this.head) {
			this.head = this.position.nextNode();
			((BilinkedNode280<I>)this.position.nextNode()).setPreviousNode(null);
			this.position.setNextNode(this.head.nextNode());
			((BilinkedNode280<I>)this.position).setPreviousNode((BilinkedNode280<I>) this.head);
			this.head.setNextNode(this.position);
			((BilinkedNode280<I>) this.position.nextNode()).setPreviousNode((BilinkedNode280<I>) this.position);
			if(this.head == this.tail) {
				this.tail = this.position;
            }
		//if is the second last
		}else if (this.position.nextNode() == this.tail) {
			((BilinkedNode280<I>)this.position.nextNode()).setPreviousNode((BilinkedNode280<I>) this.prevPosition);
			this.prevPosition.setNextNode(this.position.nextNode());
			((BilinkedNode280<I>)this.position).setPreviousNode((BilinkedNode280<I>) this.position.nextNode());
			((BilinkedNode280<I>) this.position).previousNode().setNextNode(this.position);
			this.position.setNextNode(null);
			this.tail = this.position;
		//general case
		}else {
			((BilinkedNode280<I>)this.position.nextNode()).setPreviousNode((BilinkedNode280<I>) this.prevPosition);
			this.prevPosition.setNextNode(this.position.nextNode());
			((BilinkedNode280<I>)this.position).setPreviousNode((BilinkedNode280<I>) this.position.nextNode());
			this.position.setNextNode(((BilinkedNode280<I>) this.position).previousNode().nextNode());
			((BilinkedNode280<I>) this.position).previousNode().setNextNode(this.position);
			((BilinkedNode280<I>) this.position.nextNode()).setPreviousNode((BilinkedNode280<I>) this.position);

		}
		//relocate cursor prevPosition
		this.prevPosition = ((BilinkedNode280<I>)this.position).previousNode();
	}

	/**	Iterator for list initialized to first item. 
		Analysis: Time = O(1) 
	*/
	public BilinkedIterator280<I> iterator()
	{
		return new BilinkedIterator280<I>(this);
	}

	/**	Go to the position in the list specified by c. <br>
		Analysis: Time = O(1) 
		@param c position to which to go */
	@SuppressWarnings("unchecked")
	public void goPosition(CursorPosition280 c)
	{
		if (!(c instanceof BilinkedIterator280))
			throw new InvalidArgument280Exception("The cursor position parameter" 
					    + " must be a BilinkedIterator280<I>");
		BilinkedIterator280<I> lc = (BilinkedIterator280<I>) c;
		this.position = lc.cur;
		this.prevPosition = lc.prev;
	}

	/**	The current position in this list. 
		Analysis: Time = O(1) */
	public BilinkedIterator280<I> currentPosition()
	{
		return  new BilinkedIterator280<I>(this, this.prevPosition, this.position);
	}

	
  
	/**	A shallow clone of this object. 
		Analysis: Time = O(1) */
	public BilinkedList280<I> clone() throws CloneNotSupportedException
	{
		return (BilinkedList280<I>) super.clone();
	}

	static BilinkedList280<String> emptyList= new BilinkedList280<>();
	static BilinkedList280<String> list = new BilinkedList280<>();





	/* Regression test. */
	public static void main(String[] args) {
		// TODO
		BilinkedIterator280<String> itr = new BilinkedIterator280<>(emptyList);
		try {
			itr.goLast();
			// Case 1: an exception did not occur .
			System.out.println("Error: Exception expect but did not occur.");
		}
		catch(ContainerEmpty280Exception e) {
			// Case 2: Expected exception , do nothing .
		}
		catch(Exception e) {
			// Case 3: Some other , unexpected exception occurred .
			System . out . println ( " ERROR : C o n t a i n e r E m p t y 2 8 0 E x c e p t i o n expected , " +
					" a different exception occurred . " );
		}

		BilinkedNode280<String> apple = list.createNewNode("Apple");
		BilinkedNode280<String> pear = list.createNewNode("Pear");
		BilinkedNode280<String> melon = list.createNewNode("Melon");
		BilinkedNode280<String> mango = list.createNewNode("Mango");

		list.insertLast(apple.item());
		list.insertLast(pear.item());
		list.insertLast(melon.item());
		list.insertLast(mango.item());

		BilinkedIterator280<String> itr2 = new BilinkedIterator280<>(list);

		try {
			itr2.goBack();
			// Case 1: an exception did not occur .
			System.out.println("Error: Exception expect but did not occur.");
		}
		catch(BeforeTheStart280Exception e) {
			// Case 2: Expected exception , do nothing .
		}
		catch(Exception e) {
			// Case 3: Some other , unexpected exception occurred .
			System . out . println ( " ERROR : BeforeTheStart280Exception expected , " +
					" a different exception occurred . " );
		}
		itr2.goLast();
		if(!"Mango".equals(itr2.cur.item()) ) {
			System.out.println("Error, cursor should in the node of mango but it currently is " + itr2.cur.item());
		}

		list.insertFirst("Lychee");
		if(!"Lychee".equals(list.head.item())) {
			System.out.println("Error, the first node should be the node of lychee but it currently is " + list.head.item());
		}
		list.insertLast("Watermelon");
		if(!"Watermelon".equals(list.tail.item())) {
			System.out.println("Error, the last node should be the node of watermelon but it currently is " + list.head.item());
		}
		System.out.println("Current list " + list);

		BilinkedIterator280<String> iterator280 = list.iterator();
		iterator280.goFirst();
		iterator280.goForth();
		list.goPosition(iterator280);
		list.deleteItem();
		System.out.println("Current list " + list);
		System.out.println("Expect list: Lychee, Pear, Melon, Mango, Watermelon");
		list.deleteFirst();
		System.out.println("Current list " + list);
		System.out.println("Expect list: Pear, Melon, Mango, Watermelon");
		list.deleteLast();
		System.out.println("Current list " + list);
		System.out.println("Expect list: Pear, Melon, Mango");
		list.goLast();
		if(!"Mango".equals(list.position.item())) {
			System.out.println(" ERROR : expected goLast () to be Mango , got : "
					+ list.position.item() );
		}
		list.goFirst();
		list.goBack();
		System.out.println("Current list " + list);
		System.out.println("Expect list: Melon, Pear, Mango");





	}
} 
