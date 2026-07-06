import { Component, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { PetService } from '../../services/pet.service';
import { PetEventService } from '../../services/pet-event.service';

import { Pet } from '../../models/pet';
import { PetEvent } from '../../models/pet-event';



@Component({
  selector: 'app-dashboard',
  imports: [
    FormsModule
  ],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss'
})
export class Dashboard implements OnInit {


  pets = signal<Pet[]>([]);

  events = signal<PetEvent[]>([]);



  editando = false;


  petEdit!: Pet;




  tiposEvento = [

    { icon:'💉', label:'Vacina' },

    { icon:'🏥', label:'Veterinário' },

    { icon:'💊', label:'Medicamento' },

    { icon:'⚖️', label:'Peso' },

    { icon:'📷', label:'Foto' },

    { icon:'❤️', label:'Memória' },

    { icon:'🐾', label:'Passeio' },

    { icon:'✈️', label:'Viagem' },

    { icon:'🎓', label:'Treino' },

    { icon:'🏆', label:'Conquista' },

    { icon:'🛁', label:'Banho' },

    { icon:'🍖', label:'Alimentação' },

    { icon:'🎂', label:'Aniversário' },

    { icon:'🏡', label:'Adoção' },

    { icon:'🦷', label:'Dentição' },

    { icon:'✂️', label:'Tosa' },

    { icon:'🧸', label:'Brinquedo' },

    { icon:'🌳', label:'Parque' },

    { icon:'🦴', label:'Outro' }

  ];





  novoEvento = {

    title:'',

    description:'',

    type:'',

    eventDate:''

  };





  constructor(

    private petService: PetService,

    private eventService: PetEventService

  ){}




  ngOnInit(){

    this.carregarDados();

  }






  carregarDados(){



    this.petService.findAll()

      .subscribe(data => {

        this.pets.set(data);

      });





    this.eventService.findAll()

      .subscribe(data => {

        this.events.set(data);

      });



  }







  selecionarTipo(tipo:any){


    this.novoEvento.type =
      tipo.icon + ' ' + tipo.label;


  }







  salvarEvento(){



    const evento = {


      ...this.novoEvento,


      pet:{

        id:1

      }


    };




    this.eventService.create(evento)

      .subscribe(() => {



        this.carregarDados();




        this.novoEvento = {

          title:'',

          description:'',

          type:'',

          eventDate:''

        };



      });


  }








  excluirEvento(id:number){


    this.eventService.delete(id)

      .subscribe(() => {


        this.carregarDados();


      });


  }








  editarPet(pet:Pet){


    this.petEdit = {

      ...pet

    };


    this.editando = true;


  }








  salvarPet(){



    this.petService.update(

      this.petEdit.id,

      this.petEdit

    )

    .subscribe(() => {



      this.editando = false;



      this.carregarDados();



    });



  }




}
