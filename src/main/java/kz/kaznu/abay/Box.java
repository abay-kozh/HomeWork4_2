package kz.kaznu.abay;

public class Box {
        private int length;
        private int width;
        private int height;
        private String colour;
        private String open = "открыть";
        private String closed = "закрыть";
        private boolean openOrClosed;
        private boolean isSmthInside;
        private String item;

        // Создаем сеттеры для всех характеристик
        public void setLength(int length){
            this.length = length;
        }

        public void setWidth(int width){
            this.width = width;
        }

        public void setHeight(int height){
            this.height = height;
        }

        public void setColour(String colour){
            this.colour = colour;
        }

        public void setItem(String item){
            this.item = item;
        }

        // Создаем конструктор для коробки
        public Box(int length, int width, int height, String colour) {
            this.length = length;
            this.height = height;
            this.width = width;
            this.colour = colour;
        }

        //Создаем метод по открытрию коробки
        public void openBox(String status1){
            if (status1.equals(open)){
                System.out.println("Вы открыли коробку");
                openOrClosed = true;
            }
            else{
                System.out.println("Пожалуйства, введите действие открыть или закрыть");
            }
        }

        //Метод по закрытию коробки
        public void closeBox(String status2){
            if (status2.equals(closed)) {
                System.out.println("Вы закрыли коробку");
                openOrClosed = false;
            }
            else{
                System.out.println("Пожалуйства, введите действие открыть или закрыть");
            }
        }

        //Метод по засовыванию что-то в коробку
        public void put(String itemPut){
            if (openOrClosed == true){
                if (isSmthInside == true){
                    System.out.println("В коробке уже что-то есть, опустошите ее");
                }
                else {
                    item = itemPut;
                    System.out.println("Вы положили внутрь " + item);
                    isSmthInside = true;
                }
            } else {
                System.out.println("Сначала откройте коробку");
            }
        }

        //Метод по вытаскиванию чего-то из коробки
        public void out(){
            if (openOrClosed == true) {
                if (isSmthInside == true) {
                    System.out.println("Вы выкинули " + item);
                    item = "пустота";
                    isSmthInside = false;
                } else {
                    System.out.println("В коробке ничего нет");
                }
            }
            else {
                System.out.println("Сначала откройте коробку");
            }
        }

        //Метод по покраске коробки
        public void paint(String newColour){
            this.colour = newColour;
            System.out.println("Коробку перекрасили в - " + newColour);
        }

        public void info(){
            System.out.println("Информация о коробке :");
            System.out.println("Размер: " + width + "x" + height + "x" + length);
            System.out.println("Цвет: " + colour);
            System.out.println("Состояние: " + (openOrClosed ? "открыта" : "закрыта"));
            System.out.println("Внутри находится - " + item);
        }
}
