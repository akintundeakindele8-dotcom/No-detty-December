function toPrintLastLine(number){
	if(number < 2){
		console.log("A partridge in a pear tree\n")
	}
	else{
		console.log("And a partridge in a pear tree\n")
	}
}
function toPrintFirstline(){
	console.log("My true love gave to me")
}
function printVerseLine2(){
	console.log("Two Turtle doves")
}
function printVerseLine3(){
	console.log("Three French hens")
}
function printVerseLine4(){
	console.log("Four calling birds")
}
function printVerseLine5(){
	console.log("Five golden rings")
}
function printVerseLine6(){
	console.log("Six geese a-laying")
}
function printVerseLine7(){
	console.log("Seven swans a-swimming")
}
function printVerseLine8(){
	console.log("Eight maids a-milking")
}
function printVerseLine9(){
	console.log("Nine ladies dancing")
}
function printVerseLine10(){
	console.log("Ten lords a-leaping")
}
function printVerseLine11(){
	console.log("Eleven pipers piping")
}
function printVerseLine12(){
	console.log("Twelve drummers drumming")
}
function printDay(number){
	console.log("On the %d day of Christmas", number)
		
} 


let counter = 0
while(counter < 12){
	counter++
	switch(counter){
				case 1:
					printDay(counter)
					toPrintFirstline()
					toPrintLastLine(counter)
					break

				case 2:
					printDay(counter)
					toPrintFirstline()
					printVerseLine2()
					toPrintLastLine(counter)
					break

				case 3:
					printDay(counter)
					toPrintFirstline()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break


				case 4:
					printDay(counter)
					toPrintFirstline()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break


				case 5:
					printDay(counter)
					toPrintFirstline()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break


				case 6:
					printDay(counter)
					toPrintFirstline()
					printVerseLine6()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break


				case 7:
					printDay(counter)
					toPrintFirstline()
					printVerseLine7()
					printVerseLine6()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break


				case 8:
					printDay(counter)
					toPrintFirstline()
					printVerseLine8()
					printVerseLine7()
					printVerseLine6()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break


				case 9:
					printDay(counter)
					toPrintFirstline()
					printVerseLine12()
					printVerseLine11()
					printVerseLine10()
					printVerseLine9()
					printVerseLine8()
					printVerseLine7()
					printVerseLine6()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break		



				case 10:
					printDay(counter)
					toPrintFirstline()
					printVerseLine10()
					printVerseLine9()
					printVerseLine8()
					printVerseLine7()
					printVerseLine6()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break		



				case 11:
					printDay(counter)
					toPrintFirstline()
					printVerseLine11()
					printVerseLine10()
					printVerseLine9()
					printVerseLine8()
					printVerseLine7()
					printVerseLine6()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break		




				case 12:
					printDay(counter)
					toPrintFirstline()
					printVerseLine12()
					printVerseLine11()
					printVerseLine10()
					printVerseLine9()
					printVerseLine8()
					printVerseLine7()
					printVerseLine6()
					printVerseLine5()
					printVerseLine4()
					printVerseLine3()
					printVerseLine2()
					toPrintLastLine(counter)
					break		
			}
		}
	


