export class UserRegistrationDTO {
    constructor(
        public username: string,
        public password: string,
        public role: string,
        public fullName: string,
        public contactNumber: string,
        public email: string,
        public subject?: string,
        public yearsOfExperience?: number,
        public dateOfBirth?: Date,
        public address?: string
    ) {}
}
 