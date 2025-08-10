#include <stdio.h>
#include <stdlib.h>

struct node {
    int data;
    struct node *prev, *next;
};

struct node* start = NULL;

struct node* createNode() {
    struct node *n;
    n = (struct node*)malloc(sizeof(struct node));
    return n;
}


void insertAtFirst() {
    struct node* temp;
    temp = createNode();
    
    printf("Enter any element: ");
    scanf("%d", &temp->data);

    temp->prev = NULL;
    temp->next = NULL;

    if (start == NULL) {
        start = temp;
    } else {
        start->prev = temp;
        temp->next = start;
        start = temp;
    }
}

