import java.io.FileNotFoundException;
import java.io.IOException;

public class ParentVisibility {

	protected  void show() throws IOException{
	        System.out.println("Parent show()");
	    }
}

class ChildVisibility  extends ParentVisibility{
	protected void show() throws IOException {
        System.out.println("child show()");
    }
}

class Testing{
	public static void main(String[] args) throws IOException {
		ChildVisibility parent=new ChildVisibility();
		parent.show();
		
	}
	
}