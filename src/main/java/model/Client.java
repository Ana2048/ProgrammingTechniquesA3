package model;

 public class Client {
        private int id;
        private String name;
        private String surname;
        private String email;
        private String address;
        private int age;

        public Client(){

        }

        public Client(int id, String name, String surname, String email, String address, int age) {
            this.id = id;
            this.name = name;
            this.surname = surname;
            this.email = email;
            this.address = address;
            this.age = age;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSurname() {
            return surname;
        }

        public void setSurname(String surname) {
            this.surname = surname;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public String toString() {
            return "Client{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", surname='" + surname + '\'' +
                    ", email='" + email + '\'' +
                    ", address='" + address + '\'' +
                    ", age=" + age +
                    '}';
        }

 }
