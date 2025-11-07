import java.util.*;
import java.util.Random;

/*
The parameters that defined the code below, which is an implementation of Dijkstra's Algorithm, are as follows:

You have three batteries, with 4200, 2700, and 1600 mAh (milli-Amp-hours), respectively. The 2700 and 1600-mAh batteries are fully charged 
(containing 2700 mAh and 1600 mAh, respectively), while the 4200-mAh battery is empty, with 0 mAh. You have a battery transfer device which has 
a 'source' battery position and a `target' battery position. When you place two batteries in the device, it instantaneously transfers as many 
mAh from the source battery to the target battery as possible. Thus, this device stops the transfer either when the source battery has no mAh remaining 
or when the destination battery is fully charged (whichever comes first).

But battery transfers aren't free! The battery device is also hooked up to your phone by bluetooth, and automatically charges you a number of cents equal 
to however many mAh it just transferred.
	
The goal in this problem is to determine whether there exists a sequence of transfers that leaves exactly 1200 mAh either in the 2700-mAh battery or the 1600-mAh 
battery, and if so, how little money you can spend to get this result.
*/

public class WertzCodeSample1 {

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> rootNode = new ArrayList<ArrayList<Integer>>();
        rootNode.add(new ArrayList<>(Arrays.asList(2700, 1600, 0, 0))); //creating 2d array so that each node is its own list
        
        int output = batteryTransfers(rootNode, 1200);
        double outputCents = output;
        
        System.out.println("Battery transfer cost is: ");
        System.out.println(output + "mAh, or $" + outputCents/1000);
    }
    
    public static int batteryTransfers(ArrayList<ArrayList<Integer>> rootNode, int endGoal){
        //battery A can never exceed 2700, battery B can never exceed 1600, battery C can never exceed 4200
        int nodeAMax = 2700;
        int nodeBMax = 1600;
        int nodeCMax = 4200;
        boolean goalMet = false;
        int idealCost = 0;
        
        while (goalMet == false){ //while A or B do not have a weight of 1200, keep going
            
            //get current values from current item in queue
            int nodeA = rootNode.get(0).get(0);
            int nodeB = rootNode.get(0).get(1);
            int nodeC = rootNode.get(0).get(2);
            int currentTotal = rootNode.get(0).get(3);
            
            //poll item from queue
            rootNode.remove(0);
            
            //if current goal has been met, finish
            if (nodeA == endGoal || nodeB == endGoal){
                goalMet = true;
                idealCost = currentTotal;
                continue;
            }
            
            //if nodeC is empty, move everything from nodeA or nodeB into it
            if (nodeC == 0){ 
                rootNode.add(new ArrayList<>(Arrays.asList(nodeA-nodeA, nodeB, nodeC+nodeA, currentTotal+nodeA)));
                rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeB-nodeB, nodeC+nodeB, currentTotal+nodeB)));
            }
            
            //if node C is equal to amount from nodeA or nodeB, move everything from remaining node until nodeC is full
            else if (nodeC == nodeAMax || nodeC == nodeBMax){ 
                int differenceToMax = nodeCMax - nodeC; //check for amount left to fill
                
                if (nodeB == 0) //if nodeA is empty, move everything possible from nodeB to nodeC until nodeC is full
                    rootNode.add(new ArrayList<>(Arrays.asList(nodeA-differenceToMax, nodeB, nodeC+differenceToMax, currentTotal+differenceToMax)));
                if (nodeA == 0) //if nodeB is empty, move everything possible from nodeA to nodeC until nodeC is full
                    rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeB-differenceToMax, nodeC+differenceToMax, currentTotal+differenceToMax)));
                else if (nodeC == nodeBMax && nodeA < nodeAMax)
                    rootNode.add(new ArrayList<>(Arrays.asList(nodeA-nodeA, nodeB, nodeC+nodeA, currentTotal+nodeA)));
                else if (nodeC == nodeAMax && nodeB < nodeBMax)
                    rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeB-nodeB, nodeC+nodeB, currentTotal+nodeB)));
            }
            
            //if nodeC is full, move max amount possible into nodeA or nodeB
            else if (nodeC == nodeCMax){
                if (nodeA == 0) //if nodeA is empty and nodeC is full, move max amount from nodeC to nodeA
                    rootNode.add(new ArrayList<>(Arrays.asList(nodeAMax, nodeB, nodeC-nodeAMax, currentTotal+nodeAMax)));
                if (nodeB == 0) //if nodeB is empty and nodeC is full, move max amount from nodeC to nodeB
                    rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeBMax, nodeC-nodeBMax, currentTotal+nodeBMax)));
            }
            
            //if nodeC is neither empty, full, or does NOT equal the max amount of nodeA or nodeB
            else{ 
                int distanceToMove;
                if (nodeA == nodeAMax){ //if nodeA is full, move most possible amount from nodeA to nodeB
                    distanceToMove = nodeBMax - nodeB;
                    rootNode.add(new ArrayList<>(Arrays.asList(nodeA-distanceToMove, nodeB+distanceToMove, nodeC, currentTotal+distanceToMove)));
                }
                else if (nodeB == nodeBMax){//if nodeB is full, move most possible amount from nodeB to nodeA
                    if ((nodeA+nodeB < nodeAMax))
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA+nodeB, nodeB-nodeB, nodeC, currentTotal+nodeB)));
                    else{
                        distanceToMove = (nodeAMax - nodeA); //amount until full
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA+distanceToMove, nodeB-distanceToMove, nodeC, currentTotal+distanceToMove)));
                    }
                }
                else if (nodeA == 0){ //if nodeA is empty, move max amount from nodeC to nodeA
                    if(nodeC < nodeAMax)
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA+nodeC, nodeB, nodeC-nodeC, currentTotal+nodeC)));
                    else{
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA+nodeAMax, nodeB, nodeC-nodeAMax, currentTotal+nodeAMax)));
                    }
                }
                else if(nodeB == 0){ //if nodeB is empty, move max amount from nodeC to nodeB
                    if(nodeC < nodeBMax)
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeB+nodeC, nodeC-nodeC, currentTotal+nodeC)));
                    else{
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeB+nodeBMax, nodeC-nodeBMax, currentTotal+nodeBMax)));
                    }
                }
                else{ //if all else fails, pick a random place to move a random amount within the maximum to, something that should never realistically happen since this explores both options at the start.
                    Random rand = new Random();
                    int rando = rand.nextInt(6);
                    if (rando == 0) //move from nodeB to nodeA
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA+nodeB, nodeB-nodeB, nodeC, currentTotal+nodeB)));
                    if (rando == 1) //move from nodeA to nodeB
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA-nodeA, nodeB+nodeA, nodeC, currentTotal+nodeA)));
                    if (rando == 2) //move from nodeC to nodeA
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA+nodeC, nodeB, nodeC-nodeC, currentTotal+nodeC)));
                    if (rando == 3) //move froom nodeA to nodeC
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA-nodeA, nodeB, nodeC+nodeA, currentTotal+nodeA)));
                    if (rando == 4) //move from nodeC to nodeB
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeB+nodeC, nodeC-nodeC, currentTotal+nodeC)));
                    if (rando == 5) //move from nodeB to nodeC
                        rootNode.add(new ArrayList<>(Arrays.asList(nodeA, nodeB-nodeB, nodeC+nodeB, currentTotal+nodeB)));
                }
            }
            
            if (rootNode.get(0).get(3) > rootNode.get(1).get(3)){ //if moveAmount of first item in queue is bigger than moveAmount of second item, swap their places
                ArrayList<Integer> tempMove = new ArrayList(rootNode.get(0));
                rootNode.remove(0);
                rootNode.add(tempMove);
            } //thankfully, this only happens at the beginning because after that, there is always one working item and one in the queue and the one being modified will always be added to
            
            //Print queue, so every action can be tracked at the end of the step
            for(int i = 0; i < rootNode.size(); i++){
                for(int j = 0; j < rootNode.get(i).size(); j++){
                    System.out.print(rootNode.get(i).get(j) + ", ");
                }
                System.out.println("");
            }
            System.out.println("");
        }
        return idealCost;
    }
}
