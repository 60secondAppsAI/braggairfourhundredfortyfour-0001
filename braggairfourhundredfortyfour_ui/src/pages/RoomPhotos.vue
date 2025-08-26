<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <roomPhoto-table
            v-if="roomPhotos && roomPhotos.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:roomPhotos="roomPhotos"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-room-photos="getAllRoomPhotos"
             >

            </roomPhoto-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import RoomPhotoTable from "@/components/RoomPhotoTable";
import RoomPhotoService from "../services/RoomPhotoService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    RoomPhotoTable,
  },
  data() {
    return {
      roomPhotos: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllRoomPhotos(sortBy='roomPhotoId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await RoomPhotoService.getAllRoomPhotos(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.roomPhotos.length) {
					this.roomPhotos = response.data.roomPhotos;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching roomPhotos:", error);
        }
        
      } catch (error) {
        console.error("Error fetching roomPhoto details:", error);
      }
    },
  },
  mounted() {
    this.getAllRoomPhotos();
  },
  created() {
    this.$root.$on('searchQueryForRoomPhotosChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllRoomPhotos();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllRoomPhotos('roomPhotoId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
