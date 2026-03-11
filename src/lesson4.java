 void main() {
    //Задача 1
    var dog = 8.0;
    var cat = 3.6;
    var paper = 763789.;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
     //Задача 2
     dog = dog + 4;
     cat = cat + 4;
     paper = paper + 4;
         System.out.println(dog);
         System.out.println(cat);
         System.out.println(paper);
     //Задача 3
     dog = dog - 3.5;
     cat = cat - 1.6;
     paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
     //Задача 4
     var friend = 19;
        System.out.println(friend);
     friend = friend + 2;
        System.out.println(friend);
     friend = friend / 7;
        System.out.println(friend);
     //Задача 5
     var frog = 3.5;
        System.out.println(frog);
     frog = frog + 10;
        System.out.println(frog);
     frog = frog / 3.5;
        System.out.println(frog);
     frog = frog + 4;
        System.out.println(frog);
     //Задача 6
     var weightBoxer1 = 78.2;
     var weightBoxer2 = 82.7;
     var generalWeightBoxer = weightBoxer1 + weightBoxer2;
         System.out.println(generalWeightBoxer);
     var differenceWeightBoxer = weightBoxer2 - weightBoxer1; // Из большего вычераю меньшее для исключения отрицательного результата
        System.out.println(differenceWeightBoxer);
     //Задача 7
     var surplusWeightBoxer = weightBoxer2 % weightBoxer1;
        System.out.println(surplusWeightBoxer);
     //Задача 8
     var watch = 680;
     var workDay = 8;
     var employees = watch / workDay;
        System.out.println("Всего работников в компании — " + employees + " человек");
     //Задача 9
     var newEmployees =employees + 94;
     var justDays = newEmployees * workDay;
        System.out.println("Если в компании работает " + newEmployees + " человек, то всего " +justDays+ " часов работы может быть поделено между сотрудниками");
 }

