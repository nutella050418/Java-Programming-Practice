package 과제001;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Blackjack {
	
	 public static void main(String[] args) 
	 {
		Scanner sc = new Scanner(System.in);

		System.out.println(" /$$$$$$$  /$$        /$$$$$$   /$$$$$$  /$$   /$$       /$$$$$   /$$$$$$   /$$$$$$  /$$   /$$");
		System.out.println("| $$__  $$| $$       /$$__  $$ /$$__  $$| $$  /$$/      |__  $$  /$$__  $$ /$$__  $$| $$  /$$/");
		System.out.println("| $$  \\ $$| $$      | $$  \\ $$| $$  \\__/| $$ /$$/          | $$ | $$  \\ $$| $$  \\__/| $$ /$$/ ");
		System.out.println("| $$$$$$$ | $$      | $$$$$$$$| $$      | $$$$$/           | $$ | $$$$$$$$| $$      | $$$$$/  ");
		System.out.println("| $$__  $$| $$      | $$__  $$| $$      | $$  $$           | $$ | $$__  $$| $$      | $$  $$  ");
		System.out.println("| $$  \\ $$| $$      | $$  | $$| $$    $$| $$\\  $$          | $$ | $$  | $$| $$    $$| $$\\  $$ ");
		System.out.println("| $$$$$$$/| $$$$$$$$| $$  | $$|  $$$$$$/| $$ \\  $$       /$$$$$$| $$  | $$|  $$$$$$/| $$ \\  $$");
		System.out.println("|_______/ |________/|__/  |__/ \\______/ |__/  \\__/      |______/|__/  |__/ \\______/ |__/  \\__/");
		System.out.println();
		System.out.println("Welcome to Blackjack");
		System.out.print("Type Start to start: ");
		String start = sc.nextLine();

		if (!start.equalsIgnoreCase("Start")) 
		{
		    System.out.println("Game canceled.");
		    sc.close();
		    return;
		}

		if (args.length < 2) 
		{
		    System.out.println("Usage: java Blackjack <seed> <playerCount>");
		    sc.close();
		    return;
		}

	    int seed = Integer.parseInt(args[0]);
	    int playerCount = Integer.parseInt(args[1]);
	        
	    if (playerCount < 1 || playerCount > 5) 
	    {
	        System.out.println("The number of players must be between 1 and 5.");
	        return;
	    }

	    Deck deck = new Deck();       // Create the deck.
	    deck.shuffle(seed);           // Shuffle the deck.
	        
	    Hand[] players = new Hand[playerCount];
	    players[0] = new Player("Player1");

	    for (int i = 1; i < playerCount; i++) 
	    {
	        players[i] = new Computer("Player" + (i + 1));
	    }

	    House house = new House("House");

	    for (int i = 0; i < playerCount; i++) 
	    {
	        players[i].addCard(deck.dealCard());
	    }
	    house.addCard(deck.dealCard());

	    for (int i = 0; i < playerCount; i++) 
	    {
	        players[i].addCard(deck.dealCard());
	    }
	    house.addCard(deck.dealCard());

	    System.out.println(house.hiddenString());
	    for (int i = 0; i < playerCount; i++) 
	    {
	        System.out.println(players[i].showHand());
	    }

	    if (house.getBestValue() == 21) 
	    {
	        System.out.println();
	        System.out.println("House has Blackjack!");
	        System.out.println(house.showHand());

	        System.out.println();
	        System.out.println("Result");
	        for (int i = 0; i < playerCount; i++) 
	        {
	            System.out.println(players[i].getName() + ": Lose");
	        }
	        return;
	    }

	    // Scanner sc = new Scanner(System.in);

	    System.out.println();
	    System.out.println("--- Player1 turn ---");
	    ((Player)players[0]).playTurn(deck, sc);

	    for (int i = 1; i < playerCount; i++) 
	    {
	        System.out.println();
	        System.out.println("--- Player" + (i + 1) + " turn ---");
	        ((Computer)players[i]).playTurn(deck);
	    }

	    System.out.println();
	    System.out.println("--- House turn ---");
	    house.playTurn(deck, null);

	    System.out.println();
	    System.out.println("--- Game Results ---");

	    int houseScore = house.getBestValue();
	    boolean houseBust = house.isBust();

	    System.out.println(house.showHandWithState());

	    for (int i = 0; i < playerCount; i++) 
	    {
	        Hand p = players[i];
	        String result;

	        if (p.isBust()) 
	        {
	            result = "Lose";
	        } 
	        else if (houseBust) 
	        {
	            result = "Win";
	        } 
	        else if (p.getBestValue() > houseScore) 
	        {
	            result = "Win";
	        } 
	        else if (p.getBestValue() < houseScore) 
	        {
	            result = "Lose";
	        } 
	        else 
	        {
	            result = "Draw";
	        }

	        System.out.println("[" + result + "] " + p.showHandWithState());
	    }

	    sc.close();
	        
	    }
	}

	class Card 
	{
	    private element info;

	    public Card(int value, String name) 
	    {
	        info = new element(value, name);
	    }

	    public int getValue() 
	    {
	        return info.getvalue();
	    }

	    public String getName() 
	    {
	        return info.getname();
	    }

	    public boolean isAce() 
	    {
	        return getName().startsWith("A");
	    }
		
	}

	class Deck 
	{
		private Card[] deck;
	    private int cardsUsed;

	    public Deck() 
	    {
	    deck = new Card[52];
	    String[] suits = {"c", "h", "d", "s"};
	    String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

	    int idx = 0;
	    for (int i = 0; i < ranks.length; i++) 
	    {
	        for (int j = 0; j < suits.length; j++) 
	        {
	            int val;
	            if (ranks[i].equals("A")) 
	            {
	                val = 11;
	            } else if (ranks[i].equals("J") || ranks[i].equals("Q") || ranks[i].equals("K")) 
	            {
	                val = 10;
	            } else {
	                val = Integer.parseInt(ranks[i]);
	            }

	                deck[idx] = new Card(val, ranks[i] + suits[j]);
	                idx++;
	            }
	        }
	        cardsUsed = 0;
	    }

	    public void shuffle(int seed) 
	    {
	        Random random = new Random(seed);
	        for (int i = deck.length - 1; i > 0; i--) 
	        {
	            int rand = (int)(random.nextInt(i + 1));
	            Card temp = deck[i];
	            deck[i] = deck[rand];
	            deck[rand] = temp;
	        }
	        cardsUsed = 0;
	    }

	    public Card dealCard() 
	    {
	        if (cardsUsed == deck.length)
	            throw new IllegalStateException("No cards are left in the deck.");

	        cardsUsed++;
	        return deck[cardsUsed - 1];
	    }
	}
	
	class element
	{
		 private int cardvalue;
		 private String cardname;

		 public element(int vvalue, String rank) 
		 {
		    cardvalue = vvalue;
		    cardname = rank;
		 }

		    public int getvalue() 
		    {
		        return cardvalue;
		    }

		    public String getname() 
		    {
		        return cardname;
		    }
		
		
	}
	
	class Hand 											// Set of cards in your hand
	{
		protected ArrayList<Card> cards = new ArrayList<>();
		protected String name;

		public Hand(String name) 
		{
		    this.name = name;
		}

		public void addCard(Card c) 
		{
		    cards.add(c);
		}

		public String getName() 
		{
		    return name;
		}

		public int getBestValue() 
		{
		    int sum = 0;
		    int aceCount = 0;

		    for (Card c : cards) 
		    {
		        sum += c.getValue();
		        if (c.isAce()) 
		        {
		            aceCount++;
		        }
		    }

		    while (sum > 21 && aceCount > 0) 
		    {
		        sum -= 10;
		        aceCount--;
		    }

		        return sum;
		    }

		public boolean isBust() 
		{
		    return getBestValue() > 21;
		}

		public String cardListString() 
		{
		    StringBuilder sb = new StringBuilder();

		    for (int i = 0; i < cards.size(); i++) 
		    {
		        if (i > 0) sb.append(", ");
		        sb.append(cards.get(i).getName());
		    }

		    return sb.toString();
		}

		public String showHand() 
		{
		   return name + ": " + cardListString() + " (" + getBestValue() + ")";
		}
		
		public String showHandWithState() 
		{
		    if (isBust()) 
		    {
		        return showHand() + " - Bust!";
		    }
		    return showHand();
		}
	} 
	
	class Computer extends Hand
	{
	    private Random random = new Random();

	    public Computer(String name) 
	    {
	        super(name);
	    }

	    public void playTurn(Deck deck) 
	    {
	        while (true) 
	        {
	            int sum = getBestValue();
	            boolean hit;

	            System.out.println(showHand());

	            if (sum >= 21) 
	            {
	                System.out.println("Stand");
	                System.out.println(showHand());
	                break;
	            }

	            if (sum < 14) 
	            {
	                hit = true;
	            } 
	            else if (sum > 17) 
	            {
	                hit = false;
	            } 
	            else 
	            {
	                int is_hit = random.nextInt(2);
	                hit = (is_hit == 1);
	            }

	            if (hit) 
	            {
	                System.out.println("Hit");
	                addCard(deck.dealCard());
	                System.out.println(showHandWithState());

	                if (isBust()) 
	                {
	                    break;
	                }
	            } 
	            else 
	            {
	                System.out.println("Stand");
	                System.out.println(showHand());
	                break;
	            }
	        }
	    }
	}
	
	class Player extends Hand
	{
		public Player(String name) 
		{
	        super(name);
	    }

		public void playTurn(Deck deck, Scanner sc) 
		{
		    if (getBestValue() == 21) 
		    {
		        System.out.println(showHand());
		        System.out.println("Stand");
		        System.out.println(showHand());
		        return;
		    }

		    while (true) 
		    {
		        System.out.println(showHand());
		        String cmd = sc.nextLine().trim();

		        if (cmd.equalsIgnoreCase("Hit")) 
		        {
		            System.out.println("Hit");
		            addCard(deck.dealCard());
		            System.out.println(showHandWithState());

		            if (isBust()) 
		            {
		                break;
		            }
		        } 
		        else if (cmd.equalsIgnoreCase("Stand")) 
		        {
		            System.out.println("Stand");
		            System.out.println(showHand());
		            break;
		        } 
		        else 
		        {
		            System.out.println("Please enter Hit or Stand.");
		        }
		    }
		}
	}     		
	class House extends Hand 
	{
		public House(String name) {
	        super(name);
	    }

	    public String hiddenString() {
	        return name + ": HIDDEN, " + cards.get(1).getName();
	    }

	    public void playTurn(Deck deck, Scanner sc) 
	    {
	        while (true) 
	        {
	            int sum = getBestValue();
	            System.out.println(showHand());

	            if (sum > 21) 
	            {
	                break;
	            }

	            if (sum <= 16) 
	            {
	                System.out.println("Hit");
	                addCard(deck.dealCard());
	                System.out.println(showHandWithState());

	                if (isBust()) 
	                {
	                    break;
	                }
	            } 
	            else 
	            {
	                System.out.println("Stand");
	                System.out.println(showHand());
	                break;
	            }
	        }
	    }
	}
