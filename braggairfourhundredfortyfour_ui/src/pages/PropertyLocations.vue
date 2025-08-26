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
            <propertyLocation-table
            v-if="propertyLocations && propertyLocations.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:propertyLocations="propertyLocations"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-property-locations="getAllPropertyLocations"
             >

            </propertyLocation-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PropertyLocationTable from "@/components/PropertyLocationTable";
import PropertyLocationService from "../services/PropertyLocationService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PropertyLocationTable,
  },
  data() {
    return {
      propertyLocations: [],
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
    async getAllPropertyLocations(sortBy='propertyLocationId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PropertyLocationService.getAllPropertyLocations(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.propertyLocations.length) {
					this.propertyLocations = response.data.propertyLocations;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching propertyLocations:", error);
        }
        
      } catch (error) {
        console.error("Error fetching propertyLocation details:", error);
      }
    },
  },
  mounted() {
    this.getAllPropertyLocations();
  },
  created() {
    this.$root.$on('searchQueryForPropertyLocationsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPropertyLocations();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPropertyLocations('propertyLocationId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
