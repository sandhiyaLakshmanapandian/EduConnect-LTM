import { Component } from "@angular/core";
import { CommonModule } from "@angular/common";
import { Teacher } from "../../models/Teacher";

@Component({
    selector: "app-teacherarray",
    standalone: true,
    imports: [CommonModule],
    templateUrl: "./teacherarray.component.html",
    styleUrls: ["./teacherarray.component.scss"]
})
export class TeacherArrayComponent {

    showDetails: boolean = false;
    buttonName:string = "Show Details";
    
    


    teachers: Teacher[] = [
        {
            teacherId: 1,
            fullName: 'Jane Smith',
            contactNumber: '9876543210',
            email: "jane@example.com",
            subject: "English",
            yearsOfExperience: 15,
            logAttributes: function (): void {
                throw new Error("Function not implemented.");
            }
        },
        {
            teacherId: 2,
            fullName: 'John Doe',
            contactNumber: '9876943210',
            email: "jae@example.com",
            subject: "Maths",
            yearsOfExperience: 10,
            logAttributes: function (): void {
                throw new Error("Function not implemented.");
            }
        },

            {
    teacherId: 3,
    fullName: 'Alice Johnson',
    contactNumber: '9876543212',
    email: 'alice@example.com',
    subject: 'Science',
    yearsOfExperience: 8,
    logAttributes: function (): void {
        throw new Error("Function not implemented.");
    }
}
        

        
    ];

    toggleDetails(): void {
        this.showDetails = !this.showDetails;
        this.buttonName = this.showDetails?"Hide Details":"Show details";
    }
}