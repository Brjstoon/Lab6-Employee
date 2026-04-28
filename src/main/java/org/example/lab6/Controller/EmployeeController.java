package org.example.lab6.Controller;


import jakarta.validation.Valid;
import org.example.lab6.Model.Employee;
import org.example.lab6.Response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    ArrayList<Employee> employees = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEmbloyee(){
        return ResponseEntity.status(200).body(employees);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid Employee employee, Errors errors){

        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("Employee added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable String id, @RequestBody @Valid Employee employee, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i=0;i< employees.size();i++){
            if (employees.get(i).getID().equalsIgnoreCase(id)){
                employees.set(i,employee);
                return ResponseEntity.status(200).body(new ApiResponse("Employee updated successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }



    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id){

        for (int i=0;i< employees.size();i++){
            if (employees.get(i).getID().equalsIgnoreCase(id)){
                employees.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }


    @GetMapping("/employee-position/{position}")
    public ResponseEntity<?> employeeSearchPosition(@PathVariable String position){

        ArrayList<Employee> result = new ArrayList<>();
        for (int i=0;i<employees.size();i++){
            if (employees.get(i).getPosition().equalsIgnoreCase(position)){
                result.add(employees.get(i));
            }
        }
        if (result.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Employees with said position not found"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/employee-age/{min}/{max}")
    public ResponseEntity<?> employeeSearchAge(@PathVariable int min, @PathVariable int max){

        if (min <=25){
            return ResponseEntity.status(400).body(new ApiResponse("Minimum age is 26"));
        }else if (min > max){
            return ResponseEntity.status(400).body(new ApiResponse("Maximum age must be bigger than Minimum age"));
        }
        ArrayList<Employee> result = new ArrayList<>();

        for (int i=0;i<employees.size();i++){
            if (employees.get(i).getAge() >= min && employees.get(i).getAge() <= max){
                result.add(employees.get(i));
            }
        }
        if (result.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Employees with said age not found"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/annualleave/{id}")
    public ResponseEntity<?> leaveApplyEmployee(@PathVariable String id){

        for (int i=0;i< employees.size();i++){
            if (employees.get(i).getID().equalsIgnoreCase(id)){
                if (employees.get(i).isOnLeave()){
                    return ResponseEntity.status(400).body(new ApiResponse("Employee is already on leave."));
                }else {
                    if (employees.get(i).getAnnualLeave() >= 1){
                        employees.get(i).setOnLeave(true);
                        employees.get(i).setAnnualLeave(employees.get(i).getAnnualLeave() - 1 );
                        return ResponseEntity.status(200).body(new ApiResponse("Employee set to on leave successfully"));

                    }else {
                        return ResponseEntity.status(400).body(new ApiResponse("Employee has no annual leave remaining"));
                    }
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    @GetMapping("/employees-annualleave")
    public ResponseEntity<?> employeeSearchPosition(){

        ArrayList<Employee> result = new ArrayList<>();

        for (int i=0;i<employees.size();i++){
            if (employees.get(i).getAnnualLeave() == 0 ){
                result.add(employees.get(i));
            }
        }
        if (result.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("All Employees has annual leave"));
        }
        return ResponseEntity.status(200).body(result);
    }


    @PutMapping("/promote/{visor}/{id}")
    public ResponseEntity<?> employeePromote(@PathVariable String visor, @PathVariable String id){

        int s=-1;
        int e=-1;

        for (int i=0;i< employees.size();i++){
            if (employees.get(i).getID().equalsIgnoreCase(id)) {
                e = i;
            } else if (employees.get(i).getID().equalsIgnoreCase(visor)) {
                s = i;
            }
        }

        if (e == -1){
            return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
        }
        if (s == -1){
            return ResponseEntity.status(400).body(new ApiResponse("Requester not found"));
        }
        if (!employees.get(s).getPosition().equalsIgnoreCase("supervisor")){
            return ResponseEntity.status(400).body(new ApiResponse("Requester must be a supervisor"));
        }
        if (employees.get(e).getAge() < 30){
            return ResponseEntity.status(400).body(new ApiResponse("Employee's age must be at least 30"));
        }
        if (employees.get(e).isOnLeave()){
            return ResponseEntity.status(400).body(new ApiResponse("Employee must not be on leave"));
        }


        employees.get(e).setPosition("supervisor");
        return ResponseEntity.status(200).body(new ApiResponse("Employee Promoted successfully"));
    }
}
