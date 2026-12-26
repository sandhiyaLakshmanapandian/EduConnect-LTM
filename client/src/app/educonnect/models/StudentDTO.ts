export class StudentDTO {
    constructor(
        public studentId: number,
        public username: string,
        public password: string,
        public fullName: string,
        public dateOfBirth: Date,
        public contactNumber: string,
        public email: string,
        public address: string
    ) {}
}