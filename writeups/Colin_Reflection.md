Colin Fahmy

One of the biggest things that changed from our original plan was how much the priority feature affected the rest of the program. At first, I thought it would mostly just be changes to PickupRequest and PickupQueue, but we also had to change Mailroom, the controller, and the view so the urgent value could move through the whole program.

I understand separation of concerns a lot better now than I did earlier in the semester. Before, I mostly thought it just meant having separate model, view, and controller classes. Now I see it more as making sure each class has one clear job. The view handles input and output, the controller connects everything, and the model handles the actual logic. Keeping those separate helped because the view never had to know how the priority queue itself worked.

MVC was helpful, but it also felt like extra work sometimes because one feature could mean changing several different classes. We also had some integration problems when method names or signatures didn’t match between what different people were working on. If we started over, I think we would agree on those connections earlier and test everything together sooner.

The priority feature showed me that our design worked, but it also showed where it could have been planned better. If I redid the design, I would make the connection between the controller, Mailroom, and PickupQueue clearer from the start.

My use of GenAI changed throughout the semester too. At first I mostly used it for debugging and understanding errors. Later, I started giving it more context and asking more specific questions about our actual code and rubric. For this project, it helped the most with tests, edge cases, and checking whether we were meeting the requirements, but we still had to run everything ourselves and decide what suggestions actually fit our project.