import {Component} from '@angular/core';
import { Teacher } from '../../models/Teacher';


@Component({
    selector : 'app-teacher-sample',
    standalone :true,
    templateUrl: './teachersample.component.html',
    styleUrls:['./teachersample.component.scss']

})
export class TeacherSampleComponent  {

    teacher:Teacher = new Teacher(1,'Jane Smith','9876543210',"jane@example.com","English",15);
  
}
