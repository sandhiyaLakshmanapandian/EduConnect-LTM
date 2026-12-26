export class TeacherDTO {
    constructor(
        public teacherId: number,
        public username: string,
        public password: string,
        public fullName: string,
        public contactNumber: string,
        public email: string,
        public specialty: string,
        public yearsOfExperience: number
    ) {}
}