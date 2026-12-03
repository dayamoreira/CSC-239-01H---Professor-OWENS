
    public class SimpleStringStack 
    {
        private static final int DefaultCapacity = 10; private static final int DefaultExpansionFactor = 2;
        private int capacity; private int expansionFactor; private int size = 0;
        private String[] contents;
        public SimpleStringStack() 
        {
            this(DefaultCapacity, DefaultExpansionFactor);
        }
        public SimpleStringStack(int capacity, int expansionFactor) 
        {
        if (capacity < 1 || expansionFactor < 2) 
            {
                throw new IllegalArgumentException(); 
            }this.capacity = capacity;
                this.expansionFactor = expansionFactor; contents = new String[capacity];
        }   
        public void push(String s) 
            {
                if (size == capacity) 
                    {
                        capacity *= expansionFactor; String[] newContents = new String[capacity];
                    }
                for (int i = 0; i < size; i++) 
                    {
                        newContents[i] = contents[i];
                    }
                contents = newContents;
            }    
        contents[size] = s;
        size++; 
    }
    public String peek() 
        {
            if (size == 0) 
                {
                    return null; 
                }
                    return contents[size - 1];
        }
    public String pop() 
        {
            if (size == 0) 
                {
                    return null;
                }
        }
        
