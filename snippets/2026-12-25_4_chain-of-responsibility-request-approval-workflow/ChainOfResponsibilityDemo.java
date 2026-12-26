// Title: Chain of Responsibility - Request Approval Workflow

// Demonstrates the Chain of Responsibility pattern where multiple handlers process
// a request in sequence, each deciding whether to handle it or pass it to the next.
// Use this when you have a sequence of handlers that may process a request, like
// approval workflows, logging levels, or event processing pipelines.

public class ChainOfResponsibilityDemo {
    
    static abstract class ApprovalHandler {
        protected ApprovalHandler next;
        
        public void setNext(ApprovalHandler next) {
            this.next = next;
        }
        
        public void handle(Request request) {
            if (canApprove(request)) {
                approve(request);
            } else if (next != null) {
                next.handle(request);
            } else {
                System.out.println("Request denied: " + request.amount + " - no authority");
            }
        }
        
        protected abstract boolean canApprove(Request request);
        protected abstract void approve(Request request);
    }
    
    static class Manager extends ApprovalHandler {
        protected boolean canApprove(Request request) {
            return request.amount <= 1000;
        }
        
        protected void approve(Request request) {
            System.out.println("Manager approved: $" + request.amount);
        }
    }
    
    static class Director extends ApprovalHandler {
        protected boolean canApprove(Request request) {
            return request.amount <= 5000;
        }
        
        protected void approve(Request request) {
            System.out.println("Director approved: $" + request.amount);
        }
    }
    
    static class VP extends ApprovalHandler {
        protected boolean canApprove(Request request) {
            return request.amount <= 25000;
        }
        
        protected void approve(Request request) {
            System.out.println("VP approved: $" + request.amount);
        }
    }
    
    static class CEO extends ApprovalHandler {
        protected boolean canApprove(Request request) {
            return true;
        }
        
        protected void approve(Request request) {
            System.out.println("CEO approved: $" + request.amount);
        }
    }
    
    record Request(int amount) {}
    
    public static void main(String[] args) {
        ApprovalHandler manager = new Manager();
        ApprovalHandler director = new Director();
        ApprovalHandler vp = new VP();
        ApprovalHandler ceo = new CEO();
        
        manager.setNext(director);
        director.setNext(vp);
        vp.setNext(ceo);
        
        manager.handle(new Request(500));
        manager.handle(new Request(3000));
        manager.handle(new Request(12000));
        manager.handle(new Request(50000));
        manager.handle(new Request(1000000));
    }
}
