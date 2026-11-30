import java.util.List;

public class DepartmentManager { 
    DepartmentFileHandler df;
    DepartmentManager(DepartmentFileHandler df){
      this.df=df;
    }
    Department findDepartmentById(String id){
        return df.findDepartmentById(id);
    }
    Department findDepartmentByName(String Name){
        return df.findDepartmentByName(Name);
    }
    boolean addDepartment(Department dept){
         if (dept == null || dept.getId() == null || dept.getName() == null) {
        return false;
    } 
        String id=dept.getId().trim();
        String name=dept.getName().trim();
          if (id.isEmpty() || name.isEmpty()) {
        return false;
    }
       Department namefound=df.findDepartmentByName(name.toLowerCase()); 
       Department idfound=df.findDepartmentById(id); 
       
       if (namefound==null && idfound==null) {
        df.addDepartment(dept);
        return true;  } 
        return false;


    }
    boolean removeDepartmentbyId(String id){
         Department dept=df.findDepartmentById(id);
         if (dept!=null){
           return removeDepartment(dept); 

         } 
        return false;
    }

    boolean removeDepartment(Department dept){
         if (dept == null || dept.getId() == null || dept.getName() == null) {
        return false;
    } 
        String id=dept.getId().trim();
        String name=dept.getName().trim();
          if (id.isEmpty() || name.isEmpty()) {
        return false;
    }
     Department namefound=df.findDepartmentByName(name.toLowerCase()); 
     Department idfound=df.findDepartmentById(id);
      if (namefound!=null && idfound!=null) {
        df.removeDepartment(dept);
        return true;  } 
        return false;



    }
    List<Department> getDepartments(){
        return df.getDepartmentsStored();

    }
   
}
