import {Component} from '@angular/core';
import { Teacher } from '../../models/Teacher';
import { CommonModule } from '@angular/common';
import { UpperCasePipe,LowerCasePipe,TitleCasePipe,DecimalPipe } from '@angular/common';


@Component({
    selector : 'app-teachersample',
    standalone :true,
    imports: [CommonModule],
    templateUrl: './teachersample.component.html',
    styleUrls:['./teachersample.component.scss']

})
export class TeacherSampleComponent  {

    teacher:Teacher = new Teacher(1,'Jane Smith','9876543210',"jane@example.com","English",15);

     logTeacherAttributes():void{
        this.teacher.logAttributes();
 }
  
}


