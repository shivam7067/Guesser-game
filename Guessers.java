// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class Guessers {
   public guesser() {
   }

   public static void winner() {
      new gussers();
      new players();
      int var2 = guesser.gussers.g();
      int var3 = guesser.players.player1data();
      int var4 = guesser.players.player2data();
      int var5 = guesser.players.player3data();
      if (var2 == var3) {
         if (var2 == var4 && var2 == var5) {
            System.out.println("ALL PLAYER WON THE GAME");
         } else if (var2 == var4) {
            System.out.println("PLAYER1 AND PLAYER2 WON THE GAME");
         } else if (var2 == var5) {
            System.out.println("PLAYER1 AND PLAYER3 WON THE GAME");
         } else {
            System.out.println("PLAYER1 WON THE GAME");
         }
      } else if (var2 == var4) {
         if (var2 == var5) {
            System.out.println("PLAYER2 AND PLAYER3 WON THE GAME");
         } else {
            System.out.println("PLAYER2 WON THE GAME");
         }
      } else if (var2 == var5) {
         System.out.println("PLAYER3 WON THE GAME");
      } else {
         System.out.println("ALL PLAYER LOST THE GAME");
      }

   }

   public static void rungame(int var0) {
      if (var0 == 0) {
         System.out.println("-----END GAME-----");
      } else {
         winner();
         System.out.println();
         System.out.println("PRESS 1 FOR RESTART GAME");
         System.out.println();
         System.out.println("PRESS 0 FOR END GAME");
         Scanner var1 = new Scanner(System.in);
         int var2 = var1.nextInt();
         rungame(var2);
      }
   }

   public static void main(String[] var0) {
      System.out.println("-----START GAME-----");
      rungame(1);
   }

   public static class input {
      public input() {
      }

      public static int guess() {
         Scanner var0 = new Scanner(System.in);
         int var1 = var0.nextInt();
         return var1;
      }
   }

   public static class gussers {
      static input in = new input();
      static int gusser;

      public gussers() {
      }

      static int g() {
         System.out.println("GUESSER GUESS THE NUMBER5");
         input var10000 = in;
         gusser = guesser.input.guess();
         return gusser;
      }
   }

   public static class players {
      static input in = new input();
      static int player1;
      static int player2;
      static int player3;

      public players() {
      }

      public static int player1data() {
         System.out.println("PLAYER1 GUES YOUR NUMBER");
         input var10000 = in;
         player1 = guesser.input.guess();
         return player1;
      }

      public static int player2data() {
         System.out.println("PLAYER2 GUES YOUR NUMBER");
         input var10000 = in;
         player2 = guesser.input.guess();
         return player2;
      }

      public static int player3data() {
         System.out.println("PLAYER3 GUES YOUR NUMBER");
         input var10000 = in;
         player3 = guesser.input.guess();
         return player3;
      }
   }
}
