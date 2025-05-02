Program Coordinates;
Uses crt;

var inc: integer;
Begin
inc := 0;
Window(1, 1, 80, 25);
TextBackground(Blue);
clrscr;
while inc <=3 do

Begin
Sound(2000);
Delay(1000);
NoSound;
Delay(1000);
inc:= inc + 1;
End;

ReadLn();
End.