public class watches {
    public class Watches {
        private String price;
        private String size;
        private String color;
        private String gender;

        // Empty constructor (required by Firestore)
        public Watches() {}

        // Constructor with fields
        public Watches(String price, String size, String color, String gender) {
            this.price = price;
            this.size = size;
            this.color = color;
            this.gender = gender;
        }

        // Getters and Setters
        public String getPrice() { return price; }
        public void setPrice(String price) { this.price = price; }

        public String getSize() { return size; }
        public void setSize(String size) { this.size = size; }

        public String getColor() { return color; }
        public void setColor(String color) { this.color = color; }

        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }
    }

}
